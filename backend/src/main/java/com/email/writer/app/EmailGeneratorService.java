package com.email.writer.app;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Map;

@Service
public class EmailGeneratorService {

	private final WebClient webClient;

	@Value("${gemini.api.url}")
	private String geminiAPIUrl;

	@Value("${gemini.api.key}")
	private String geminiApiKey;

	public EmailGeneratorService(WebClient webClient) {
		this.webClient = webClient;
	}

	public String generateEmailReply(EmailRequest emailRequest) {

		String prompt = buildPrompt(emailRequest);

		Map<String, Object> requestBody = Map.of(
				"contents", List.of(
						Map.of(
								"parts", List.of(
										Map.of("text", prompt)
								)
						)
				)
		);

		String response = webClient.post()
				.uri(geminiAPIUrl)
				.header("Content-Type", "application/json")
				.header("x-goog-api-key", geminiApiKey)
				.bodyValue(requestBody)
				.retrieve()
				.onStatus(status -> status.is4xxClientError() || status.is5xxServerError(), clientResponse ->
						clientResponse.bodyToMono(String.class)
								.flatMap(body -> reactor.core.publisher.Mono.error(new RuntimeException(body)))
				)
				.bodyToMono(String.class)
				.block();

		return extractResponseContent(response);
	}

	private String extractResponseContent(String response) {
		try {
			ObjectMapper mapper = new ObjectMapper();
			JsonNode rootNode = mapper.readTree(response);
			return rootNode
					.path("candidates")
					.get(0)
					.path("content")
					.path("parts")
					.get(0)
					.path("text")
					.asText();
		} catch (Exception e) {
			return "Error processing request: " + e.getMessage();
		}
	}

	private String buildPrompt(EmailRequest emailRequest) {
		StringBuilder prompt = new StringBuilder();
		prompt.append("Generate a professional email reply for the following email content. Please don't generate a subject line. ");

		if (emailRequest.getTone() != null && !emailRequest.getTone().isEmpty()) {
			prompt.append("Use a ").append(emailRequest.getTone()).append(" tone. ");
		}

		prompt.append("\nOriginal email:\n").append(emailRequest.getEmailContent());

		return prompt.toString();
	}
}