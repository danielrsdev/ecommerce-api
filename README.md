# Ecommerce API

API REST desenvolvida como solução para o desafio técnico Backend Java Junior, com foco em um sistema simplificado de e-commerce.

## Tecnologias utilizadas

- Java 17
- Spring Boot 3
- Spring Data JPA
- Spring Security
- PostgreSQL
- Maven
- SpringDoc OpenAPI / Swagger

## Funcionalidades

- CRUD de categorias
- CRUD de produtos
- CRUD de clientes
- CRUD de pedidos
- Paginação nas listagens
- Filtros dinâmicos para produtos
- Validação com Bean Validation
- Tratamento global de exceções
- Documentação com Swagger

## Pré-requisitos

- Java 17+
- Maven 3.8+
- PostgreSQL

## Configuração do banco de dados

Crie um banco PostgreSQL e configure as credenciais no arquivo `application.properties` ou `application.yml`.

Exemplo:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/ecommerce_db
spring.datasource.username=postgres
spring.datasource.password=sua_senha
spring.jpa.hibernate.ddl-auto=update
```

## Como executar o projeto

1. Clone o repositório:

```bash
git clone https://github.com/danielrsdev/ecommerce-api.git
```

2. Acesse a pasta do projeto:

```bash
cd ecommerce-api
```

3. Execute a aplicação:

```bash
./mvnw spring-boot:run
```

No Windows, também pode usar:

```bash
mvnw.cmd spring-boot:run
```

## Swagger

Após subir a aplicação, acesse:

[http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

ou

[http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)

## Endpoints principais

### Categorias
- `POST /api/categories`
- `GET /api/categories`
- `GET /api/categories/{id}`
- `PUT /api/categories/{id}`
- `DELETE /api/categories/{id}`

### Produtos
- `POST /api/products`
- `GET /api/products`
- `GET /api/products/{id}`
- `GET /api/products/category/{categoryId}`
- `PUT /api/products/{id}`
- `PATCH /api/products/{id}/stock`
- `DELETE /api/products/{id}`

### Clientes
- `POST /api/customers`
- `GET /api/customers`
- `GET /api/customers/{id}`
- `GET /api/customers/email/{email}`
- `PUT /api/customers/{id}`
- `DELETE /api/customers/{id}`

### Pedidos
- `POST /api/orders`
- `GET /api/orders`
- `GET /api/orders/{id}`
- `GET /api/orders/customer/{customerId}`
- `PUT /api/orders/{id}/status`
- `DELETE /api/orders/{id}`

## Testes

Para executar os testes:

```bash
./mvnw test
```

No Windows:

```bash
mvnw.cmd test
```

## Observações

- O projeto utiliza DTOs para isolar a camada de apresentação da camada de persistência.
- As respostas seguem um padrão de sucesso e erro.
- O projeto foi desenvolvido conforme os requisitos do desafio técnico.
