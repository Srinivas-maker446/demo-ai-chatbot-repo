AI Chatbot – Backend

A Spring Boot-based backend for an AI-powered chatbot that integrates with the Groq API to generate intelligent responses using a Large Language Model (LLM).


🚀 Overview

This backend handles incoming user messages, communicates with the Groq AI model, and returns generated responses to the frontend through REST APIs.


✨ Features

- RESTful API integration.
- AI-powered response generation.
- Groq API integration.
- Spring AI integration.
- JSON-based request and response handling.
- Environment variable-based API key configuration.
- Separation of controller and service layers.
- Cross-origin resource sharing (CORS) configuration for frontend integration.


🛠️ Technologies Used
- Java 17
- Spring Boot
- Spring AI
- Groq API
- Maven
- REST API
- JSON


🤖 AI Model

- Provider: Groq
- Integration: Spring AI


📂 Project Structure

backend/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/demo
│   │   │          ├── Configuration/
│   │   │          ├── Controller/
│   │   │          ├── DTO/
│   │   │          ├── Service/
│   │   │          └── GroqChatBotApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│
├── pom.xml
└── README.md



⚙️ Prerequisites

- Java 17 or higher
- Maven
- Groq API Key


🔑 Environment Configuration
Configure your Groq API key as an environment variable:

GROQ_API_KEY=your_groq_api_key


▶️ Run Locally

1. Clone the repository:

git clone https://github.com/Srinivas-maker446/demo-ai-chatbot-repo

2. Navigate into the project directory:

cd demo-ai-chatbot-repo

3. Configure your environment variables.

4. Run the application:

mvn spring-boot:run

The Spring Boot application will start on its configured port.

🔌 API Integration

The backend exposes a REST API that accepts user messages from the frontend and returns AI-generated responses.

The frontend communicates with the backend using HTTP requests and JSON payloads.


🌐 Deployment

Backend deployed using Render.


👨‍💻 Developer

Srinivas Robbi

GitHub: "Srinivas-maker446" (https://github.com/Srinivas-maker446)

---

⭐ If you find this project useful, consider giving it a star!
