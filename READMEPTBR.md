# Empréstimos

Serviço Spring Boot que determina quais modalidades de empréstimo uma pessoa tem acesso com base em idade, salário e localização.

Versão em inglês: [README.md](README.md)

Problema original: [backend-br loans problem](https://github.com/backend-br/desafios/blob/c6d938ca7982196bf72b253a090587a8560f22e7/loans/PROBLEM.md)

## Desafio

O desafio é implementar um serviço que determine quais modalidades de empréstimo uma pessoa tem acesso.

As modalidades de empréstimo analisadas são:

- Empréstimo pessoal: taxa de juros de 4%.
- Empréstimo consignado: taxa de juros de 2%.
- Empréstimo com garantia: taxa de juros de 3%.

As modalidades de empréstimo disponíveis para uma pessoa são baseadas em:

- Idade.
- Salário.
- Localização.

## API

### Requisição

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

### Resposta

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

## Requisitos

- Conceder o empréstimo pessoal se o salário do cliente for igual ou inferior a R$ 3000.
- Conceder o empréstimo pessoal se o salário do cliente estiver entre R$ 3000 e R$ 5000, se o cliente tiver menos de 30 anos e residir em São Paulo (SP).
- Conceder o empréstimo consignado se o salário do cliente for igual ou superior a R$ 5000.
- Conceder o empréstimo com garantia se o salário do cliente for igual ou inferior a R$ 3000.
- Conceder o empréstimo com garantia se o salário do cliente estiver entre R$ 3000 e R$ 5000, se o cliente tiver menos de 30 anos e residir em São Paulo (SP).

## Tecnologias

- Java 21
- Spring Boot 4
- Maven

## Executando Localmente

```bash
./mvnw spring-boot:run
```

## Executando Testes

```bash
./mvnw test
```
