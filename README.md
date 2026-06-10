# AI Powered Email Reply Assistant

This is a full-stack project that generates email replies using Google's Gemini AI.

The idea behind this project was simple. Many times we receive emails that need a quick professional response. Instead of writing replies manually every time, this application can generate a reply in seconds.

## Technologies Used

* React + Vite
* Java Spring Boot
* Google Gemini API
* Maven

## Project Structure

AI-Powered-Email-Reply-Assistant

* backend → Spring Boot application
* frontend → React application

## Features

* Paste any email content
* Generate AI-powered replies
* Fast response generation using Gemini
* Simple and clean user interface

## Demo Video

Watch the project demo here:

🎥 Demo:
https://drive.google.com/file/d/1eM4fYoYgPwHXnlr5G5p_BGnIdeMpdwFi/view?usp=sharing

## How to Run

### Backend

Go to the backend folder:

```bash
cd backend
```

Configure your Gemini API key using an environment variable.

Example:

```properties
gemini.api.key=${GEMINI_API_KEY}
```

The repository contains placeholder configuration values only. The actual API key is not stored in the source code.

Start the backend:

```bash
./mvnw spring-boot:run
```

### Frontend

Open another terminal:

```bash
cd frontend
npm install
npm run dev
```

The application will run on:

```text
http://localhost:5173
```

## What I Learned

While building this project I learned:

* Integrating Gemini API with Spring Boot
* Handling API communication between React and Spring Boot
* Managing CORS configuration
* Structuring a full-stack application
* Using environment variables for secure API key management

## Author

Pawan Katkhede


