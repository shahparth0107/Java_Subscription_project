#   Membership Program

A production-ready backend system for managing tiered membership subscriptions, built with **Spring Boot 3.2.5**, **Spring Data JPA**, and **H2 in-memory database**.

---

##  Problem Statement

Design and implement a backend system for a membership program that supports:
- Subscription-based memberships with multiple plans
- Tiered benefits (Silver, Gold, Platinum) with configurable perks
- User actions: subscribe, upgrade, downgrade, cancel
- Automatic tier evaluation based on configurable criteria
- Concurrency-safe operations

---

##  Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Java 17 |
| Framework | Spring Boot 3.2.5 |
| ORM | Spring Data JPA + Hibernate 6.x |
| Database | H2 In-Memory |
| Build Tool | Maven 3.9.x |
| Server | Apache Tomcat (embedded) |

---

##  Getting Started

### Prerequisites
- Java 17+
- Maven (or use included `./mvnw`)

### Run the application

```bash
git clone https://github.com/YOUR_USERNAME/firstclub-membership.git
cd firstclub-membership
./mvnw spring-boot:run
```

Server starts at → `http://localhost:8080`

### Access the UI

Open your browser and go to:
http://localhost:8080

---
---

## 📡 API Reference

### Plans

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/api/plans` | Get all membership plans with pricing |
| `GET` | `/api/plans/benefits` | Get benefits configured for all tiers |

### Membership

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/membership/subscribe` | Subscribe a user to a plan + tier |
| `GET` | `/api/membership/{userId}` | Get current membership status |
| `PUT` | `/api/membership/{userId}/upgrade?newTier=` | Upgrade to a higher tier |
| `PUT` | `/api/membership/{userId}/downgrade?newTier=` | Downgrade to a lower tier |
| `DELETE` | `/api/membership/{userId}/cancel` | Cancel active membership |

---

## 🧪 Sample curl Requests

### Get all plans
```bash
curl http://localhost:8080/api/plans
```

### Get tier benefits
```bash
curl http://localhost:8080/api/plans/benefits
```

### Subscribe
```bash
curl -X POST http://localhost:8080/api/membership/subscribe \
  -H "Content-Type: application/json" \
  -d '{"userId":1,"planType":"MONTHLY","tierType":"GOLD"}'
```

### Get membership status
```bash
curl http://localhost:8080/api/membership/1
```

### Upgrade tier
```bash
curl -X PUT "http://localhost:8080/api/membership/1/upgrade?newTier=PLATINUM"
```

### Downgrade tier
```bash
curl -X PUT "http://localhost:8080/api/membership/1/downgrade?newTier=SILVER"
```

### Cancel membership
```bash
curl -X DELETE http://localhost:8080/api/membership/1/cancel
```

---

## 📊 Sample Responses

### GET `/api/plans`
```json
[
  { "id": 1, "planType": "MONTHLY", "price": 99.0, "durationInDays": 30 },
  { "id": 2, "planType": "QUARTERLY", "price": 249.0, "durationInDays": 90 },
  { "id": 3, "planType": "YEARLY", "price": 799.0, "durationInDays": 365 }
]
```

### POST `/api/membership/subscribe`
```json
{
  "subscriptionId": 1,
  "userId": 1,
  "planType": "MONTHLY",
  "tierType": "GOLD",
  "status": "ACTIVE",
  "startDate": "2026-06-09T18:19:38",
  "expiryDate": "2026-07-09T18:19:38",
  "benefits": {
    "tierType": "GOLD",
    "freeDelivery": true,
    "discountPercent": 10.0,
    "exclusiveDeals": true,
    "prioritySupport": false
  }
}
```

### Error Response
```json
{
  "error": "No active subscription for user: 1"
}
```

---

## 🗃️ Seed Data

Automatically loaded on every startup via `data.sql`:

### Membership Plans
| Plan | Price | Duration |
|------|-------|----------|
| MONTHLY | ₹99 | 30 days |
| QUARTERLY | ₹249 | 90 days |
| YEARLY | ₹799 | 365 days |

### Tier Benefits
| Tier | Free Delivery | Discount | Exclusive Deals | Priority Support |
|------|--------------|----------|-----------------|-----------------|
| SILVER | ✗ | 5% | ✗ | ✗ |
| GOLD | ✓ | 10% | ✓ | ✗ |
| PLATINUM | ✓ | 20% | ✓ | ✓ |

### Tier Upgrade Criteria
| Tier | Min Orders | Min Monthly Spend | Cohort |
|------|-----------|-------------------|--------|
| SILVER | 1 | ₹0 | — |
| GOLD | 5 | ₹1,000 | GOLD_COHORT |
| PLATINUM | 15 | ₹5,000 | PREMIUM_COHORT |

### Sample Users
| ID | Name | Email | Cohort |
|----|------|-------|--------|
| 1 | Parth Shah | parth@firstclub.com | PREMIUM_COHORT |
| 2 | John Doe | john@firstclub.com | — |

---

## 🏗️ Design Highlights

### 1. Layered Architecture
Controller → Service (Interface) → ServiceImpl → Repository → Database

Each layer has a single responsibility. Controllers never touch repositories directly.

### 2. Configurable Tier Benefits
Benefits are stored in `TierBenefitConfig` table — not hardcoded. Adding a new perk or changing a discount requires only a DB update, zero code changes.

### 3. Configurable Tier Evaluation
`TierConfig` stores criteria per tier (min orders, min spend, cohort name). `TierEvaluationService` reads these at runtime — new criteria = new row in DB.

### 4. Concurrency Safety
`Subscription` entity has `@Version` field — enables **optimistic locking**. If two requests try to update the same subscription simultaneously, one succeeds and the other gets an `OptimisticLockException`, preventing data corruption.

### 5. Transactional Integrity
All write operations (`subscribe`, `upgrade`, `downgrade`, `cancel`) are annotated with `@Transactional` — if any step fails, the entire operation rolls back.

### 6. Background Scheduler
`MembershipScheduler` runs every midnight via `@Scheduled(cron = "0 0 0 * * *")` — automatically marks expired subscriptions without any manual intervention.

### 7. Global Exception Handling
`@RestControllerAdvice` catches all exceptions and returns consistent JSON error responses with proper HTTP status codes.

---

## 🔒 Concurrency Note

The `Subscription` entity uses JPA optimistic locking:

```java
@Version
private Long version;
```

This prevents the **lost update problem** — where two concurrent requests both read the same subscription, make changes, and one silently overwrites the other. With `@Version`, the second write detects a version mismatch and throws an exception instead of corrupting data.

---

## 📝 Configuration

`src/main/resources/application.properties`:

```properties
server.port=8080
spring.h2.console.enabled=true
spring.datasource.url=jdbc:h2:mem:firstclubdb;DB_CLOSE_DELAY=-1
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.defer-datasource-initialization=true
spring.sql.init.mode=always
```

---

## 👨‍💻 Author

**Parth Shah**
B.Tech Computer Engineering — CHARUSAT (2025)
Backend Developer — Java | Node.js | Spring Boot
