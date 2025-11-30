# weighing-processor

Weighing Processor Microservice built with **Java 17** and **Spring Boot 3** to handle truck scale readings, aggregate multiple weighings, persist transport transactions, and expose reporting endpoints (weights, profits, and costs).

The service is designed to receive raw readings from multiple scales coming from ESP32 - IoT devices, temporarily buffer them in **Redis**, aggregate the values, and store a final `TransportTransaction` in an **H2 in-memory database** via JPA.

---

## Features

- **Receive scale readings**
    - `POST /execute` receives a single weighing from a scale (`WeighingRequest`).
    - Readings are temporarily stored in Redis and aggregated.

- **Aggregate weighings**
    - When enough readings are collected for the same truck/scale, a final transaction is created.
    - Profit and sell cost are calculated based on grain occurrences.

- **Register domain entities**
    - `POST /trucks` – register a truck by plate.
    - `POST /scales` – register a scale.
    - `POST /branches` – register a branch.
    - `POST /grains` – register a grain.

- **Query transactions and reports**
    - `GET /transactions` – retrieve a stored transport transaction.
    - `GET /weights` – list net weights filtered by branch, plate, grain and/or time range.
    - `GET /profits` – list profit percentages.
    - `GET /costs` – list sell costs.

---

## Tech Stack

- **Language:** Java 17
- **Framework:** Spring Boot 3 (Web, Actuator, Data JPA, Data Redis)
- **Database:** H2 (in-memory)
- **Cache / Message Buffer:** Redis
- **ORM:** JPA / Hibernate
- **Build Tool:** Maven (with wrapper `mvnw`)
- **Boilerplate Reduction:** Lombok
- **Testing (configured):** Spock + Groovy (test dependencies in `pom.xml`)

---

## Running the application

- Start Redis container with docker
- run the command line: `.\mvnw spring-boot:run`

---

## Future Improvements

- Add integration and unit tests using Spock (already configured in pom.xml).
- Migrate from the in-memory H2 database to a persistent relational database (e.g., PostgreSQL or MySQL) to ensure data durability and support production workloads.
- Add a complete docker-compose.yml with:

  - API container 
  - Redis container

- Add validation annotations (@NotNull, @Valid) to request models.
- Add OpenAPI/Swagger documentation. 
- Add authentication/authorization.
- Improve error handling, create exceptions for each case and add a `@ControllerAdvice` if needed.
- Create UML documentation, including use case and class diagrams, to better illustrate the system’s architecture and main flows.