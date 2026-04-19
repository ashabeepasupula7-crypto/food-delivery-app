# Food delivery — microservices (learning project)

Spring Boot microservices for a food-ordering flow: **API Gateway**, **Netflix Eureka**, **MySQL**, **JWT** auth, **Kafka** notifications, **Docker Compose** for local full stack.

## Stack

- Java 17, Spring Boot 3.x  
- Spring Cloud Gateway, Eureka  
- MySQL (JPA/Hibernate)  
- Kafka (order events → notification consumer)  
- Docker / Docker Compose  

## Run everything (Docker)

From the **repository root**:

```bash
docker compose up --build -d
```

Wait until services register (Eureka: [http://localhost:8761](http://localhost:8761)).

### Default ports

| Service              | Port |
|----------------------|------|
| API Gateway          | 8080 |
| User service         | 8081 |
| Restaurant service   | 8082 |
| Order service        | 8083 |
| Notification service | 8084 |
| Eureka               | 8761 |
| MySQL                | 3306 |
| Kafka                | 9092 |

Call APIs through the **gateway**: `http://localhost:8080` (e.g. `/api/users/health`).

## Postman

Import `postman/food-delivery.postman_collection.json`. Set collection variable `baseUrl` to `http://localhost:8080` if needed. Suggested order: **Register → Login → Create restaurant → Add menu item → Place order**.

## Configuration and secrets

- **Source defaults** in `application.properties` use **dev-only** placeholders (`foodapp_local_dev`, JWT string starting with `dev_jwt_…`). They are safe to commit for a **demo** repo.  
- **Do not** use those defaults in production.  
- For Docker overrides, copy `.env.example` to `.env` and set `MYSQL_ROOT_PASSWORD` and `JWT_SECRET` there (`.env` is listed in `.gitignore`).  
- Never commit real production passwords or JWT signing keys.

## Local run without Docker (optional)

Run MySQL and Kafka on the host, start Eureka, then each service with the same env variable names as in Docker (`MYSQL_URL`, `EUREKA_SERVER_URL`, `KAFKA_BOOTSTRAP_SERVERS`, etc.).

## Kafka note

Root `docker-compose.yml` uses **Bitnami Kafka (KRaft)**. The older Confluent + Zookeeper file under `kafka-setup/` is optional; do not run both brokers on port `9092` at the same time.
