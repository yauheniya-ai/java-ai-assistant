# Java AI Assistant

This is a minimal AI chatbot web application built with **Java Spring Boot** and the **OpenAI API**. The app allows users to select an AI model and ask questions, displaying responses in a simple web interface.

<div align="center">
  <img src="screenshot.png" alt="A minimal ChatGPT-style mockup built with Java Spring Boot." />
  <br>
  <em>A minimal ChatGPT-style mockup built with Java Spring Boot.</em>
</div>

## Features
- Select an AI model from a dropdown menu
- Type a question and get an answer via OpenAI API
- Minimalistic, clean web UI

## Prerequisites
- Java 21
- Maven
- OpenAI API key

## Setup

1. Clone the repository:
   ```bash
   git clone https://github.com/yauheniya-ai/java-ai-assistant.git
   cd java-ai-assistant
   ```

2. Set your OpenAI API key:
    ```bash
    export OPENAI_API_KEY="your_api_key_here"
    ```

3. Build and run the application:
    ```bash
    mvn clean spring-boot:run
    ```

4. Open your browser at http://localhost:8080 to use the chatbot.

## Project Structure

```bash
java-ai-assistant
├── pom.xml                 # Maven configuration, dependencies, build info
├── src
│   └── main
│       ├── java
│       │   └── com/example/aiassistant
│       │       ├── AiAssistantApplication.java     # Spring Boot main application entry point
│       │       ├── controller
│       │       │   └── AssistantController.java    # Handles HTTP POST requests to /ask
│       │       └── service
│       │           └── OpenAiAssistantService.java # Calls OpenAI API and processes responses
│       └── resources
│           ├── application.yml                     # Spring Boot configuration, API keys, etc.
│           └── static
│               ├── images/models                   # PNG icons for each AI model in dropdown
│               └── index.html                      # Frontend UI for chat interface
└── target                                          # Compiled classes and build output

```


## Usage

1. Select a model from the dropdown menu at the top left.
2. Type your question in the input box at the bottom.
3. Press **Enter** or click the **send button** (black circle arrow) to submit.
4. The AI response will appear in the chat window above the input box.


## License

MIT
