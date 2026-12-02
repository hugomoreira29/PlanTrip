# PlanTrip

Full-stack trip planner: a REST API built with Spring Boot and a React frontend.

## Features

- Trips with a day-by-day itinerary and places to visit
- Automatic coordinates for places using OpenStreetMap (Nominatim), with caching and rate limiting
- Trip budget: expenses by category in any currency
- Budget summary converted to a chosen currency (Frankfurter exchange rates, cached)
- Registration and login with JWT; each user only sees their own trips
- Invite members to a trip by email
- Public read-only share link for a trip
- Weather forecast for each day (Open-Meteo)
- Order a day's places by the shortest route (OSRM)
- Consistent error responses in Problem Details format (RFC 9457)

## Stack

- Backend: Java 21, Spring Boot, Spring Security (JWT), JPA, Flyway, PostgreSQL
- Testing: JUnit 5, Mockito, MockMvc, Testcontainers
- Frontend: React, TypeScript, Vite (in development)
- Infrastructure: Docker, GitHub Actions

## Prerequisites

- Java 21
- Docker

## Getting started (development)

1. Start the database (from the repository root):
   ```bash
   docker compose up -d
   ```

2. Start the backend:
   ```bash
   cd plantrip-api
   ./mvnw spring-boot:run
   ```

3. Open the API documentation (Swagger UI): http://localhost:8080/swagger-ui.html

## Running tests

With Docker running (Testcontainers starts a temporary PostgreSQL for the tests):

```bash
cd plantrip-api
./mvnw test
```

## Running with Docker

Build the image and run the API in a container, using the database started with `docker compose`:

```bash
cd plantrip-api
docker build -t plantrip-api .
docker run --rm -p 8080:8080 -e SPRING_DATASOURCE_URL=jdbc:postgresql://host.docker.internal:5432/plantrip plantrip-api
```

## Project status

- [x] Phase 0: Setup
- [x] Phase 1: Trips and itinerary
- [x] Phase 2: Map
- [x] Phase 3: Budget
- [x] Phase 4: Users and security
- [x] Phase 5: Technical extras
- [x] Phase 6: Quality
- [ ] React frontend