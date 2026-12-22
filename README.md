# Grocery Budget Planner API

A Spring Boot REST API for managing grocery budgets and expenses. It tracks how much of each budget is spent and what is left.

This was the final project for a Java course.

## Technologies Used
- Java 17
- Spring Boot 3.3.5
- Spring Data JPA
- PostgreSQL
- Hibernate
- Lombok
- Maven

## System Architecture
- **Controller Layer** – Handles HTTP requests and responses
- **Service Layer** – Contains business logic
- **Repository Layer** – Handles database operations
- **DTO Layer** – Separates request/response models from entities
- **Entity Layer** – Defines database tables

## Entities
- **User** – Application user
- **Budget** – Monthly or custom budget
- **Expense** – Individual expense linked to a budget
- **Category** – Expense category (e.g. Food, Transport)
- **Store** – Store where expense was made (e.g. Lidl, Amazon)

## API Documentation

### Budgets
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/budgets | Create a budget |
| GET | /api/budgets | Get all budgets |
| GET | /api/budgets/{id} | Get budget by ID |
| GET | /api/budgets/{id}/remaining | Get remaining amount |

### Expenses
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/expenses/{budgetId} | Add expense to budget |
| GET | /api/expenses | Get all expenses |
| GET | /api/expenses/budget/{budgetId} | Get expenses by budget |
| GET | /api/expenses/budget/{budgetId}/date-range?startDate=&endDate= | Filter a budget by date range |
| GET | /api/expenses/category/{categoryId} | Get expenses by category |
| GET | /api/expenses/search?keyword= | Search expenses by title |
| GET | /api/expenses/date-range?startDate=&endDate= | Filter by date range |
| GET | /api/expenses/amount-range?min=&max= | Filter by amount range |
| DELETE | /api/expenses/{id} | Delete expense |

### Categories
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/categories | Create category |
| GET | /api/categories | Get all categories |
| GET | /api/categories/{id} | Get category by ID |
| DELETE | /api/categories/{id} | Delete category |

### Stores
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/stores | Create store |
| GET | /api/stores | Get all stores |
| DELETE | /api/stores/{id} | Delete store |

### Users
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/users | Create user |
| GET | /api/users | Get all users |
| GET | /api/users/{id} | Get user by ID |
| DELETE | /api/users/{id} | Delete user |

## How to Run

### Prerequisites
- Java 17
- PostgreSQL
- Maven

### Database Configuration
1. Create a PostgreSQL database named `grocery_budget_db`
2. The app connects as user `postgres`. Set your own password in the `DB_PASSWORD` environment variable, or change it in `src/main/resources/application.properties`.

The tables are created automatically when the app starts.

### Running the Application
```bash
mvn spring-boot:run
```
The API will be available at `http://localhost:8080`

### Running Tests
```bash
mvn test
```

## Example

```bash
curl -X POST http://localhost:8080/api/budgets \
  -H "Content-Type: application/json" \
  -d '{"name": "December groceries", "totalAmount": 200}'
```

## Author

Jona Imeri
