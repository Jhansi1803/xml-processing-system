# XML Processing Dashboard

## Overview

This project is a concurrent XML processing pipeline with an operator dashboard.

The system accepts a list of XML feed URLs, processes them asynchronously, extracts structured records, stores the results in PostgreSQL, and provides a React-based dashboard for monitoring jobs and tasks.

---

## Technology Stack

### Backend

* Java 21
* Spring Boot
* Spring Data JPA
* PostgreSQL
* Docker
* Maven

### Frontend

* React
* Vite
* Axios

---

## Features

### Backend

* Create XML processing jobs
* Process multiple XML URLs asynchronously
* Download XML feeds over HTTP
* Parse XML content
* Store extracted records in PostgreSQL
* Track job status
* Track task status
* REST APIs for monitoring jobs and tasks

### Frontend

* Create processing jobs
* Submit multiple XML URLs
* Display job creation status
* Show job information returned from backend

---

## API Endpoints

### Create Job

POST /jobs

Request:

```json
{
  "urls": [
    "https://huggingface.co/blog/feed.xml",
    "https://techmeme.com/feed.xml"
  ]
}
```

Response:

```json
{
  "id": "job-id",
  "status": "PENDING",
  "totalUrls": 2
}
```

### Get All Jobs

GET /jobs

### Get Job Details

GET /jobs/{id}

### Get Job Tasks

GET /jobs/{id}/tasks

### Get Task Records

GET /jobs/{id}/tasks/{taskId}/records

---

## Project Structure

```text
xml-processing-system
│
├── backend
│   ├── Spring Boot Application
│   └── PostgreSQL Integration
│
├── frontend
│   ├── React Application
│   └── Dashboard UI
│
└── docker-compose.yml
```

---

## How To Run

### Start PostgreSQL

```bash
docker-compose up -d
```

### Start Backend

```bash
cd backend/xml-processor/xml-processor

mvn spring-boot:run
```

Backend runs on:

```text
http://localhost:8081
```

### Start Frontend

```bash
cd frontend

npm install

npm run dev
```

Frontend runs on:

```text
http://localhost:5173
```

---

## Backend Design Decisions

### Concurrency Model

The application uses Spring Boot asynchronous processing with `@Async`.

Each XML URL is processed independently, allowing multiple XML feeds to be downloaded and parsed concurrently.

### Persistence

PostgreSQL is used for storing:

* Jobs
* Tasks
* Extracted Records

### Processing Flow

1. Create Job
2. Create Task for each URL
3. Download XML
4. Parse XML
5. Store Records
6. Update Task Status
7. Update Job Status

### Logging Strategy

Application logs processing events such as:

* Job creation
* Task creation
* XML processing start
* XML processing completion
* Processing failures

---

## Frontend Design Decisions

### Framework

React with Vite was selected because it provides:

* Fast development
* Simple component structure
* Easy API integration

### API Communication

Axios is used for communication between frontend and backend services.

### State Management

React Hooks (`useState`) are used for managing local component state.

### Error Handling

Frontend displays alerts when API requests fail.

### Loading State

Buttons are disabled during API execution to prevent duplicate requests.

---

## Trade-Offs

Due to limited development time:

* Full RSS/Atom parsing can be further improved
* Advanced filtering can be extended
* Real-time updates can be enhanced using WebSockets or Server-Sent Events
* Retry policies can be expanded for production environments

---

## Scaling Considerations

### 1000 URLs

Potential Bottlenecks:

* Thread pool saturation
* Increased database writes
* Higher memory usage

Possible Improvements:

* Dedicated worker pool
* Connection pooling optimization
* Batch database inserts

### 10000 URLs

Potential Bottlenecks:

* Single application instance limitations
* Database contention
* Network throughput

Possible Improvements:

* Distributed workers
* Kafka or RabbitMQ
* Horizontal scaling
* Database partitioning
* Caching layer using Redis

---

## Future Improvements

* WebSocket-based live progress updates
* Retry mechanism with exponential backoff
* Advanced dashboard analytics
* Authentication and authorization
* Dockerized frontend and backend services
* Production monitoring and metrics

---

## Author

Jhansi Garikapati
