# Skill Jam Connect

> **EdTech platform connecting learners with mentors** — built with Java Spring Boot, deployed on AWS, serving personalized learning journeys at scale.

[![Java](https://img.shields.io/badge/Java-17-ED8B00?style=flat&logo=openjdk&logoColor=white)](https://openjdk.org)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.2-6DB33F?style=flat&logo=spring-boot&logoColor=white)](https://spring.io/projects/spring-boot)
[![AWS](https://img.shields.io/badge/AWS-FF9900?style=flat&logo=amazon-aws&logoColor=white)](https://aws.amazon.com)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-336791?style=flat&logo=postgresql&logoColor=white)](https://postgresql.org)
[![Docker](https://img.shields.io/badge/Docker-2496ED?style=flat&logo=docker&logoColor=white)](https://docker.com)

---

## Overview

Skill Jam Connect is an **EdTech mobile platform** that bridges the gap between motivated learners and passionate mentors. It features personalized learning paths, collaborative spaces, live webinars, and a mentor-matching algorithm.

Developed as a capstone project at UT Arlington (May 2024), the backend is built with Java Spring Boot and deployed as a cloud-native solution on AWS with RESTful APIs handling real-time content delivery and user authentication.

## Architecture

```
Mobile Clients (iOS / Android)
         │
         │  HTTPS / REST
         ▼
┌────────────────────────────────────────────┐
│           AWS API Gateway                   │
└──────────────────┬─────────────────────────┘
                   │
         ┌─────────▼──────────┐
         │  Spring Boot App   │  (EC2 / ECS)
         │                    │
         │  ┌──────────────┐  │
         │  │ Auth Service │  │  JWT + Spring Security
         │  ├──────────────┤  │
         │  │ User Service │  │
         │  ├──────────────┤  │
         │  │ Course Svc   │  │
         │  ├──────────────┤  │
         │  │ Matching Svc │  │  Mentor ↔ Learner algorithm
         │  ├──────────────┤  │
         │  │ Notify Svc   │  │  SQS + SNS
         │  └──────────────┘  │
         └─────────┬──────────┘
                   │
         ┌─────────▼──────────┐
         │   PostgreSQL (RDS)  │
         └────────────────────┘
```

## Features

- **Mentor-Learner Matching**: Algorithm pairs users based on skills, goals, availability, and domain
- **JWT Authentication**: Secure token-based auth with role-based access (LEARNER / MENTOR / ADMIN)
- **Course Catalog API**: CRUD endpoints for courses, modules, quizzes, and assignments
- **Real-time Notifications**: AWS SQS + SNS for session reminders and progress updates
- **Progress Tracking**: Learners and mentors track milestones and completion rates
- **Community Forums**: Discussion board endpoints for topic-based Q&A
- **Swagger/OpenAPI docs**: Full API documentation at `/swagger-ui`

## Tech Stack

| Layer | Technology |
|---|---|
| Backend | Java 17 · Spring Boot 3.2 |
| Security | Spring Security · JWT |
| Database | PostgreSQL (AWS RDS) |
| Messaging | AWS SQS · SNS |
| Storage | AWS S3 (course media) |
| Deployment | AWS EC2 · Docker |
| API | REST · OpenAPI 3.0 |
| Build | Maven |

## Project Structure

```
skill-jam-connect/
├── src/main/java/com/skilljamconnect/
│   ├── controller/
│   │   ├── AuthController.java
│   │   ├── UserController.java
│   │   ├── CourseController.java
│   │   └── MatchController.java
│   ├── model/
│   │   ├── User.java
│   │   ├── Course.java
│   │   ├── Mentor.java
│   │   └── MatchRequest.java
│   ├── service/
│   │   ├── AuthService.java
│   │   ├── MatchingService.java
│   │   └── NotificationService.java
│   └── SkilljamConnectApplication.java
├── src/main/resources/
│   └── application.yml
├── Dockerfile
├── pom.xml
└── README.md
```

## Key API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/auth/register` | Register learner or mentor |
| `POST` | `/api/auth/login` | JWT login |
| `GET` | `/api/courses` | Browse course catalog |
| `POST` | `/api/courses` | Create a course (mentor) |
| `POST` | `/api/match/request` | Request mentor match |
| `GET` | `/api/match/suggestions` | Get top 5 mentor suggestions |
| `GET` | `/api/progress/{userId}` | Get learning progress |
| `POST` | `/api/forums/{topic}/post` | Post to community forum |

## Running Locally

```bash
git clone https://github.com/rachanavarsha/skill-jam-connect.git
cd skill-jam-connect

# Start PostgreSQL (Docker)
docker run -d -e POSTGRES_PASSWORD=sjc -e POSTGRES_DB=sjcdb -p 5432:5432 postgres:15

# Run the app
./mvnw spring-boot:run
# API available at http://localhost:8080
# Swagger UI at http://localhost:8080/swagger-ui
```

## AWS Deployment

```bash
# Build Docker image
docker build -t skill-jam-connect .

# Push to ECR and deploy on ECS / EC2
aws ecr get-login-password | docker login --username AWS --password-stdin <ECR_URI>
docker tag skill-jam-connect:latest <ECR_URI>/skill-jam-connect:latest
docker push <ECR_URI>/skill-jam-connect:latest
```
