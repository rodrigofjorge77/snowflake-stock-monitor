# Snowflake Stock Monitor

Monitor de estoque em tempo real usando **Snowflake**, **Spring Boot** e **WebSocket**.  
Um scheduler consulta o banco a cada 10 segundos e envia alertas via STOMP para um dashboard HTML com semáforo de status.

---

## Arquitetura

```mermaid
flowchart TD
    SF[(Snowflake\nSTOCK_DB.PUBLIC.PRODUCT)]

    subgraph backend["Spring Boot — Backend"]
        SCH["⏱ StockScheduler\n@Scheduled 10s"]
        SVC["⚙️ StockAlertService\nGREEN › 30 · YELLOW 10–30 · RED ‹ 10"]
        REPO["🗄 ProductRepository\nJdbcTemplate"]
        PUB["📡 WebSocketPublisher\nSimpMessagingTemplate"]
        WS["🔌 WebSocket Broker\n/topic/stock"]
    end

    subgraph frontend["Browser — Frontend"]
        DASH["🖥 Dashboard HTML\nSockJS + STOMP.js"]
        UI1["🟢 Card GREEN"]
        UI2["🟡 Card YELLOW"]
        UI3["🔴 Card RED"]
    end

    SF -->|"SQL SELECT"| REPO
    REPO --> SVC
    SCH -->|"dispara"| SVC
    SVC --> PUB
    PUB --> WS
    WS -->|"WebSocket"| DASH
    DASH --> UI1
    DASH --> UI2
    DASH --> UI3

    style SF fill:#29b5e8,color:#000,stroke:#1a8ab5
    style backend fill:#1e2438,stroke:#6366f1,color:#e2e8f0
    style frontend fill:#1a2a1a,stroke:#22c55e,color:#e2e8f0
    style UI1 fill:#166534,stroke:#22c55e,color:#fff
    style UI2 fill:#78350f,stroke:#f59e0b,color:#fff
    style UI3 fill:#7f1d1d,stroke:#ef4444,color:#fff
```

---

## Como funciona

---

## Regra de alertas

| Nível | Condição | Cor |
|---|---|---|
| GREEN | estoque > 30 | Verde |
| YELLOW | estoque entre 10 e 30 | Amarelo |
| RED | estoque < 10 | Vermelho |

> Os limites são configuráveis via `application.properties`:
> ```properties
> stock.alert.green-threshold=30
> stock.alert.yellow-threshold=10
> ```

---

## Stack

| Tecnologia | Versão |
|---|---|
| Java | 17 |
| Spring Boot | 4.0.5 |
| Spring WebSocket + STOMP | — |
| Snowflake JDBC | 3.17.0 |
| Lombok | — |
| Docker | — |

---

## Pré-requisitos

- Java 17+
- Maven 3.9+ (ou use o `./mvnw` incluído)
- Conta Snowflake com a tabela `PRODUCT`
- Docker + Docker Compose (para deploy containerizado)

---

## Configuração

### 1. Tabela no Snowflake

Execute no Snowflake Worksheet:

```sql
CREATE DATABASE IF NOT EXISTS STOCK_DB;
CREATE SCHEMA IF NOT EXISTS STOCK_DB.PUBLIC;

CREATE OR REPLACE TABLE STOCK_DB.PUBLIC.PRODUCT (
    ID             NUMBER        PRIMARY KEY,
    NAME           VARCHAR(100)  NOT NULL,
    STOCK_QUANTITY NUMBER        NOT NULL
);
```

### 2. Credenciais

Crie o arquivo `src/main/resources/application-dev.properties` **(não commitado)**:

```properties
spring.datasource.url=jdbc:snowflake://<account>.snowflakecomputing.com/?warehouse=<warehouse>&db=STOCK_DB&schema=PUBLIC
spring.datasource.username=<usuario>
spring.datasource.password=<senha>
spring.datasource.driver-class-name=net.snowflake.client.jdbc.SnowflakeDriver
```

---

## Executando localmente

```bash
./mvnw spring-boot:run
```

Acesse: [http://localhost:8080](http://localhost:8080)

---

## Deploy com Docker

### 1. Configure as variáveis de ambiente

```bash
cp .env.example .env
# edite o .env com suas credenciais Snowflake
```

### 2. Suba o container

```bash
docker compose up --build -d
```

### Comandos úteis

```bash
# ver logs em tempo real
docker compose logs -f

# parar o container
docker compose down

# rebuild após mudança no código
docker compose up --build -d
```

---

## Estrutura do projeto

```
src/main/java/org/projeto/snowflakestockmonitor/
├── config/
│   ├── WebSocketConfig.java          # endpoint /ws com SockJS
│   └── StockAlertProperties.java     # @ConfigurationProperties
├── model/
│   └── StockAlert.java               # DTO com enum AlertLevel
├── repository/
│   ├── ProductRepository.java
│   └── ProductRepositoryImpl.java    # query via JdbcTemplate
├── service/
│   ├── StockAlertService.java
│   └── StockAlertServiceImpl.java    # regra GREEN/YELLOW/RED
├── scheduler/
│   └── StockScheduler.java           # @Scheduled a cada 10s
├── publisher/
│   ├── WebSocketPublisher.java
│   └── WebSocketPublisherImpl.java   # envia para /topic/stock
└── SnowflakeStockMonitorApplication.java

src/main/resources/
├── application.properties            # configurações gerais
├── application-dev.properties        # credenciais (git-ignorado)
└── static/index.html                 # dashboard HTML
```

---

## Segurança

- `application-dev.properties` e `.env` estão no `.gitignore` — **nunca commitar credenciais**
- O container Docker roda com usuário não-root (`appuser`)
- Use variáveis de ambiente para credenciais em produção
