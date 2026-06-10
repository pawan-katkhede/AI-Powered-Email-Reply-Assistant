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

**🎥 Demo:**
https://drive.google.com/file/d/1eM4fYoYgPwHXnlr5G5p_BGnIdeMpdwFi/view?usp=sharing

## How to Run

### Backend

Go to backend folder:

```bash
cd backend
```

Add your Gemini API key in `application.properties`.

```properties
gemini.api.key=YOUR_API_KEY
```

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

* How to integrate Gemini API with Spring Boot
* Handling API requests between React and Spring Boot
* Managing CORS configuration
* Structuring a full-stack application
* Using environment variables and API keys securely

## Author

Pawan Katkhede

This project was created as a learning project to improve my full-stack development skills and gain hands-on experience with AI integration.
