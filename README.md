# Converse.ai - Backend Service

A Spring Boot Rest and WebSocket backend for a voice-enabled task scheduling application. It handles user authentication, processes natural-language task requests through a local LLM over WebSockets, and manages task persistence in a MySQL database.

---

## System Architecture & Data Flow

The backend communicates with the Android frontend through REST HTTP endpoints and WebSocket:

### 1. User Authentication (HTTP REST)
* Users register or log in from dedicated onboarding and login screens on the Android client.
* Credentials are transmitted over HTTP to the Spring Boot authentication endpoints for verification and session handling.

### 2. AI Voice-to-Task Pipeline (WebSockets + Ollama)
* The Android frontend streams voice-transcribed requests to the backend via a persistent **WebSocket** connection.
* The backend processes the prompt through **Ollama** to extract structured task details (title , date , and time) and pushes the parsed result back to the frontend.
* The client displays a **10-second confirmation preview** on the UI before committing the task to the **MySQL** database.

### 3. Manual Task Creation & Update (HTTP POST)
* **Create Task:** Users can submit tasks directly from the UI via an 'HTTP POST' request, which validates and saves the record to MySQL.
* **Edit Task & Schedule:** Modifications to existing task details or scheduled times are sent to the backend via 'HTTP POST' endpoints to update the stored database records.

### 4. Fetching User & Task Display Data (HTTP GET)
* The frontend requests display data from the backend via 'HTTP GET' endpoints to retrieve the user`s name and task titles for rendering on the UI.

---

## Tech Stack

| Layer            | Technology                                                  |
|:-----------------|:------------------------------------------------------------|
| **Language**     | Java                                                        |
| **Framework**    | Spring Boot (Spring Web, Spring WebSocket, Spring Data JPA) |
| **AI Inference** | Ollama (Local LLM integration)                              | 
| **Database**     | MySQL                                                       | 
| **Build Tools**  | Maven                                                       |


---

## Local Setup & Configuration

1. **Prerequisites:** Java 17+, Maven, MySQL Server, and a running [Ollama](https://ollama.com/) instance.
2. **Database:** Create a MySQL database named 'weekly_planner_db'.
3. **Environment Variables:** Configure the required database password environment variable before starting the server:
   ```bash
   export DB_PASSWORD=your_mysql_password


















  
