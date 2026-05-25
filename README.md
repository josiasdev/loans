# Loans

Spring Boot service that determines which loan products a customer is eligible for based on age, income, and location.

Portuguese version: [READMEPTBR.md](READMEPTBR.md)

Original challenge: [backend-br loans problem](https://github.com/backend-br/desafios/blob/c6d938ca7982196bf72b253a090587a8560f22e7/loans/PROBLEM.md)

## Challenge

The service receives customer data and returns the available loan types with their interest rates.

Available loan products:

- Personal loan: 4% interest rate.
- Payroll loan: 2% interest rate.
- Guaranteed loan: 3% interest rate.

Eligibility depends on:

- Age.
- Income.
- Location.

## API

### Request

```http
POST /customer-loans
Content-Type: application/json
```

```json
{
  "age": 26,
  "cpf": "275.484.389-23",
  "name": "Vuxaywua Zukiagou",
  "income": 7000.00,
  "location": "SP"
}
```

### Response

```http
HTTP/1.1 200 OK
```

```json
{
  "customer": "Vuxaywua Zukiagou",
  "loans": [
    {
      "type": "PERSONAL",
      "interest_rate": 4
    },
    {
      "type": "GUARANTEED",
      "interest_rate": 3
    },
    {
      "type": "CONSIGNMENT",
      "interest_rate": 2
    }
  ]
}
```

## Business Rules

- Grant the personal loan if the customer's income is less than or equal to R$ 3000.
- Grant the personal loan if the customer's income is between R$ 3000 and R$ 5000, the customer is under 30 years old, and lives in Sao Paulo (SP).
- Grant the payroll loan if the customer's income is greater than or equal to R$ 5000.
- Grant the guaranteed loan if the customer's income is less than or equal to R$ 3000.
- Grant the guaranteed loan if the customer's income is between R$ 3000 and R$ 5000, the customer is under 30 years old, and lives in Sao Paulo (SP).

## Stack

- Java 21
- Spring Boot 4
- Maven

## Running Locally

```bash
./mvnw spring-boot:run
```

## Running Tests

```bash
./mvnw test
```
