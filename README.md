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
- TensorFlow 
- OpenCV for frame extraction and preprocessing

  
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

---

## Project Structure

```
Crime-Detection-System/
├── backend/
│   ├── src/main/java/com/crimedetection/
│   │   ├── config/
│   │   ├── controller/
│   │   ├── model/
│   │   ├── repository/
│   │   ├── service/
│   │   ├── security/
│   │   └── dto/
│   ├── src/main/resources/
│   │   └── application.properties
│   └── pom.xml
├── ml-service/
│   ├── main.py
│   ├── models/
│   │   ├── BaseModel.h5
│   │   ├── CustomisedCNNModel.h5
│   │   └── VGGNet1.h5
│   ├── utils/
│   │   └── frame_processor.py
│   └── requirements.txt
└── frontend/
    ├── app/
    ├── components/
    ├── public/
    ├── package.json
    └── tailwind.config.ts
```
