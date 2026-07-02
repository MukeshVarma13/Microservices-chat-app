# Simple Chat App

Simple Chat App is a full-stack chat application built as a learning project. The repository contains a React frontend, Spring Boot backend services, WebSocket-based chat functionality, and local database support through Docker.

The project is currently structured for local development and experimentation. A future deployment target is AWS, where the application can later be hosted with cloud-managed infrastructure.

## Project Overview

The application is designed around common chat-app features:

- User registration and authentication
- User profile management
- Group creation and group membership
- Real-time chat through WebSocket/STOMP
- File or media storage support through an S3-focused service
- API gateway routing for backend microservices
- Service discovery with Eureka

## Repository Structure

```text
.
|-- API/                  # Earlier monolithic Spring Boot API
|-- UI/                   # React/Vite frontend with chat, auth, and profile pages
|-- chat-ui/              # Newer React/Vite + TypeScript frontend
|-- microservice-api/     # Spring Boot microservice-based backend
`-- docker-compose.yml    # Local MySQL and MongoDB services
```

## Backend Services

The `microservice-api` directory contains the newer backend architecture:

- `api-gateway` - routes requests to backend services
- `discovery-server` - Eureka service registry
- `auth-service` - authentication, JWT, refresh tokens, and login/register flow
- `users-service` - user profile data
- `groups-service` - chat group management
- `member-service` - group membership management
- `chat-service` - chat messages and WebSocket support
- `s3-service` - file upload/storage integration layer

The `API` directory contains an earlier monolithic Spring Boot implementation of the chat backend.

## Frontend Apps

There are two frontend folders:

- `UI` - React/Vite JavaScript app with pages for login, signup, profile, and chat
- `chat-ui` - React/Vite TypeScript app, likely intended as a newer frontend iteration

Use the frontend that matches the backend flow you are actively developing.

## Local Development Requirements

Install these before running the project locally:

- Java 21
- Node.js and npm
- Docker Desktop
- Maven, or use the included Maven wrapper scripts

## Start Local Databases

From the root directory:

```bash
docker compose up -d
```

This starts:

- MySQL on host port `3307`
- MongoDB on host port `27018`

The default local database credentials in `docker-compose.yml` are intended for development only.

## Run the Frontend

For the `UI` app:

```bash
cd UI
npm install
npm run dev
```

For the `chat-ui` app:

```bash
cd chat-ui
npm install
npm run dev
```

## Run the Microservices

Start the backend services in this general order:

1. `discovery-server`
2. `api-gateway`
3. Supporting services such as `auth-service`, `users-service`, `groups-service`, `member-service`, `chat-service`, and `s3-service`

Each service includes Maven wrapper scripts. For example:

```bash
cd microservice-api/discovery-server
./mvnw spring-boot:run
```

On Windows PowerShell:

```powershell
cd microservice-api\discovery-server
.\mvnw.cmd spring-boot:run
```

Important local ports include:

- Eureka Discovery Server: `8761`
- API Gateway: `7676`
- Auth Service: `8080`

Other service ports are configured inside each service's `application.yaml` file.

## Planned AWS Deployment

This project is planned to be deployed on AWS later. The deployment approach can evolve, but a likely AWS setup may include:

- Amazon ECS or EC2 for running Spring Boot services
- Amazon RDS for MySQL
- Amazon S3 for file and media storage
- Amazon CloudFront and S3, or AWS Amplify, for hosting the frontend
- Application Load Balancer for routing traffic
- AWS Secrets Manager or Parameter Store for managing secrets
- CloudWatch for logs and monitoring

Before deployment, local development credentials and hardcoded secrets should be moved into environment variables or a secure secrets manager.

## Status

This project is under active development. The codebase currently includes both monolithic and microservice backend versions, along with multiple frontend iterations, while the final architecture continues to evolve.
