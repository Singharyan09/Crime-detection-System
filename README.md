# Crime Detection System

An AI-powered real-time surveillance system that analyzes video feeds and automatically detects suspicious activity using deep learning models.

---

## Tech Stack

**Backend**
- Java 17 + Spring Boot 3.2
- Spring Security with JWT (role-based: Admin / Officer / Citizen)
- Spring Data JPA + Hibernate
- WebSocket (STOMP protocol) for real-time alert push
- MySQL 

**Machine Learning Microservice**
- Python + FastAPI
- TensorFlow / Keras — CNN models (.h5)
- OpenCV for frame extraction and preprocessing

**Frontend**
- Next.js 14 + React 18 + TypeScript
- Tailwind CSS

**Build & Dev**
- Maven 3.9 (Spring Boot backend)
- Node.js 18+ / npm (Next.js frontend)
- pip (FastAPI microservice)

---

## Architecture

```
┌──────────────────────┐         REST + WebSocket
│   Next.js Frontend   │ ◄──────────────────────────┐
│  (React + TypeScript)│                             │
└──────────────────────┘                             │
                                         ┌───────────────────────┐
                                         │   Spring Boot Backend │
                                         │  ┌─────────────────┐  │
                                         │  │ REST Controllers │  │
                                         │  │ Spring Security  │  │
                                         │  │ WebSocket/STOMP  │  │
                                         │  │ Spring Data JPA  │  │
                                         │  └────────┬────────┘  │
                                         └───────────┼───────────┘
                              ┌────────────┐         │
                              │  MySQL 8.0 │ ◄───────┤
                              │  Database  │         │
                              └────────────┘         │ HTTP (REST)
                                              ┌──────▼──────────────┐
                                              │  FastAPI Microservice│
                                              │  TensorFlow + OpenCV │
                                              │  CNN Models (.h5)    │
                                              └─────────────────────┘
```

---

## Project Structure

```
Crime-Detection-System/
|
+-- backend/                          (Spring Boot - Java)
|   |
|   +-- src/main/java/com/crimedetection/
|   |   +-- config/                   (WebSocket, Security, CORS)
|   |   +-- controller/               (REST controllers)
|   |   +-- model/                    (Document, AlertEvent, User)
|   |   +-- repository/               (Spring Data JPA repos)
|   |   +-- service/                  (Business logic + ML bridge)
|   |   +-- security/                 (JWT filter, UserDetailsService)
|   |   +-- dto/                      (Request/Response DTOs)
|   |
|   +-- src/main/resources/
|   |   +-- application.properties    (DB, JWT, ML service config)
|   |
|   +-- pom.xml
|
+-- ml-service/                       (FastAPI - Python)
|   +-- main.py                       (FastAPI app + inference endpoint)
|   +-- models/
|   |   +-- BaseModel.h5
|   |   +-- CustomisedCNNModel.h5
|   |   +-- VGGNet1.h5
|   +-- utils/
|   |   +-- frame_processor.py        (OpenCV preprocessing)
|   +-- requirements.txt
|
+-- frontend/                         (Next.js 14)
    +-- app/
    +-- components/
    +-- public/
    +-- package.json
    +-- tailwind.config.ts
```

---
