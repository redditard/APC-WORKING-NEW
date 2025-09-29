# Tourism Platform Backend

This directory contains the backend microservices for the Vibe Coding tourism platform. The services implemented so far are:

- **tourism-core-service** – manages tours, packages, bookings, and users.
- **itinerary-service** – stores and serves detailed itineraries linked to tours.
- **api-gateway** – Spring Cloud Gateway instance that fronts all backend services and handles cross-cutting concerns (CORS, correlation IDs, routing).

## Modules

- `tourism-core-service`: Spring Boot microservice using MongoDB for core domain entities.
- `itinerary-service`: Spring Boot microservice providing CRUD APIs for itineraries.
- `api-gateway`: Spring Cloud Gateway application that exposes a single entry point for clients and proxies requests to the core and itinerary services.

Additional services (itinerary-service, API gateway) will be added in subsequent phases.

## Prerequisites

- Java 21
- Maven 3.9+
- MongoDB instance (default connection string `mongodb://localhost:27017/tourism_db`)

## Building

From each module directory:

```bash
cd tourism-core-service
mvn clean verify

cd ../itinerary-service
mvn clean verify

cd ../api-gateway
mvn clean verify
```

## Running Locally

To launch all three services with a single command, use the helper script in this directory:

```bash
./start-services.sh
```

- The script starts the itinerary service (8082), core service (8081), and API gateway (8080) in sequence, streaming their logs to `./logs/`.
- Press `Ctrl+C` to stop all services gracefully. The script will terminate the background processes and keep the log files on disk.

Optional environment variables:

- `MVN_ARGS` – additional flags passed to each `mvn spring-boot:run` invocation (for example `MVN_ARGS="-Dspring-boot.run.profiles=dev"`).
- `LOG_DIR` – override the folder used to store service logs.
- `JAVA_OPTS_<SERVICE>` – set JVM arguments per service (e.g. `JAVA_OPTS_API_GATEWAY="-Xmx768m"`).

> **Prerequisite:** Ensure MongoDB is reachable at `mongodb://localhost:27017` before running the script.

The build logs from the latest automated runs are stored one level above each module (for example `../core-service-build.log` and `../itinerary-service-build.log`).
