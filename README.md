# OrderFlow API

API REST de gerenciamento de pedidos criada com Java 21, Spring Boot, Gradle e H2. O projeto demonstra padrões de projeto em um cenário prático.

## Requisitos

- JDK 21
- Visual Studio Code
- Extensões recomendadas: Extension Pack for Java e Spring Boot Extension Pack
- Gradle 8.14+ (ou use o Gradle Wrapper, se disponível no seu ambiente)

## Como abrir no VS Code

1. Extraia o ZIP.
2. No VS Code, escolha **File > Open Folder** e selecione a pasta `orderflow-h2`.
3. Instale as extensões recomendadas quando o VS Code solicitar.
4. Aguarde a importação do projeto Gradle.
5. Confira se o VS Code está usando JDK 21.

## Executar

Se você tem Gradle instalado:

```bash
gradle bootRun
```

Executar os testes:

```bash
gradle clean test
```

A API ficará disponível em `http://localhost:8080`.

## H2 Console

- URL: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:orderflowdb`
- User: `sa`
- Password: deixe em branco

O banco é em memória: os dados são perdidos quando a aplicação é encerrada.

## Swagger

Acesse http://localhost:8080/swagger-ui.html

## Endpoints e fluxo de teste

### 1. Criar cliente

`POST /api/customers`

```json
{
  "name": "Ana Silva",
  "email": "ana@example.com"
}
```

### 2. Criar produto

`POST /api/products`

```json
{
  "name": "Teclado mecânico",
  "price": 250.00,
  "stock": 10
}
```

### 3. Criar pedido

Use os IDs retornados nas etapas anteriores.

`POST /api/orders`

```json
{
  "customerId": 1,
  "items": [
    {
      "productId": 1,
      "quantity": 2
    }
  ]
}
```

### 4. Pagar pedido

`POST /api/orders/1/pay`

```json
{
  "method": "PIX"
}
```

Métodos aceitos: `PIX` e `CREDIT_CARD`.

### 5. Consultar pedidos

- `GET /api/orders`
- `GET /api/orders/1`
- `GET /api/customers`
- `GET /api/products`

## Design Patterns demonstrados

| Padrão | Implementação | Objetivo |
|---|---|---|
| Strategy | `PaymentStrategy`, `PixPaymentStrategy`, `CreditCardPaymentStrategy` | Encapsular formas diferentes de pagamento |
| Factory | `PaymentStrategyFactory` | Selecionar a estratégia de pagamento |
| Chain of Responsibility | `OrderValidationChain` e validações | Executar validações sequenciais e independentes |
| Observer | `OrderPaidEvent` e `OrderPaidListener` | Reagir ao pagamento sem acoplar o serviço ao notificador |
| Builder | `CustomerOrder.Builder` | Construir um pedido com vários atributos |
| Facade | `OrderFacade` | Orquestrar validação, criação e pagamento do pedido |

## Observações importantes

- Pagamentos são **simulados**. Não há integração com banco, adquirente ou gateway real.
- O estoque é reduzido na criação do pedido. Em uma evolução, implemente reserva de estoque, cancelamento e estorno.
- O Observer usa eventos do Spring síncronos. Para processamento resiliente, considere eventos após commit e mensageria.
- Para produção, adicione autenticação/autorização, migrations (Flyway), logs, observabilidade, idempotência e tratamento de concorrência no estoque.
- Este repositório é uma base didática para evolução e estudo, não uma solução pronta para produção.

## Próximas evoluções sugeridas

1. Criar testes unitários para cada Design Pattern.
2. Adicionar paginação e filtros.
3. Implementar cancelamento de pedidos e devolução de estoque.
4. Adicionar Docker e CI com GitHub Actions.
5. Persistir dados em PostgreSQL em um perfil de produção.
