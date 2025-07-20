# ChatGPT Spring Boot Web Project

This sample project demonstrates how to build a simple web interface for ChatGPT using Spring Boot.

## Features

- REST endpoint `/api/chat` that proxies messages to the OpenAI ChatGPT API.
- Static front-end page located at `src/main/resources/static/index.html` for quick interaction.

## Requirements

- JDK 17 or later
- Maven 3.9+
- An OpenAI API key

## Running

1. Set the OpenAI API key either in `application.properties` or as an environment variable `OPENAI_API_KEY`.
2. Execute `mvn spring-boot:run`.
3. Open `http://localhost:8080` in your browser.

