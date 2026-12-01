# E-Commerce Backend Platform

A Java 17 / Spring Boot REST API starter for product catalog, customer accounts, shopping carts, order placement, JWT authentication, and role-based authorization. It uses MySQL with Spring Data JPA, Flyway migrations, OpenAPI/Swagger UI, and Docker Compose.

## Run locally

Requirements: Docker and Docker Compose (or Java 17+ and Maven).

```bash
cp .env.example .env
docker compose up --build
```

- API: `http://localhost:8080/api`
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`

For running without Docker, start MySQL, configure the environment variables in `.env.example`, then run `mvn spring-boot:run`.

## API overview

| Method | Path | Access | Purpose |
|---|---|---|---|
| POST | `/api/auth/register` | Public | Register a customer |
| POST | `/api/auth/login` | Public | Get a JWT |
| GET | `/api/products` | Public | Search/list active products |
| GET | `/api/products/{id}` | Public | Product details |
| POST/PUT/DELETE | `/api/products` | ADMIN | Manage catalog |
| GET | `/api/cart` | CUSTOMER | View current cart |
| POST | `/api/cart/items` | CUSTOMER | Add/update quantity |
| DELETE | `/api/cart/items/{productId}` | CUSTOMER | Remove an item |
| POST | `/api/orders` | CUSTOMER | Place an order from cart |
| GET | `/api/orders` | CUSTOMER | List own orders |
| GET | `/api/orders/{id}` | CUSTOMER | View own order |
| GET | `/api/admin/orders` | ADMIN | List all orders |

Use `Authorization: Bearer <token>` for protected endpoints. New registrations receive the `CUSTOMER` role only; assign `ADMIN` through a controlled administrative process, never from public registration input.

## Example

```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H 'Content-Type: application/json' \
  -d '{"email":"shopper@example.com","password":"ChangeThis123!","fullName":"Demo Shopper"}'
```

Login to obtain a token, then use it to add products to the cart and place an order. Seed a product through Swagger after creating an admin account or insert one through a trusted operator workflow.

## Configuration

Copy `.env.example` to `.env`. Set a long, random `JWT_SECRET` (at least 32 bytes). Do not use the example secret outside local development or commit real credentials. Database schema changes are managed by Flyway; Hibernate validates the schema at startup.

## Performance and safety notes

The project includes pagination, indexed lookup fields, transactional checkout, optimistic inventory versioning, and DTO projections at API boundaries. No measured 35% improvement is claimed by this starter; benchmark against representative workloads before making performance claims. Payment processing is intentionally out of scope: orders are marked `PENDING` and no card details are collected or stored.

## Tests

```bash
mvn test
```

## License

MIT.
