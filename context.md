# Projeto: snowflake-stock-monitor

## Objetivo
Monitor de estoque em tempo real usando Snowflake + WebSocket + Spring Boot.
O scheduler verifica o estoque a cada 10 segundos e envia alertas via WebSocket
para um dashboard HTML com semáforo verde/amarelo/vermelho.

## Stack
- Java 17
- Spring Boot 3.2.x
- Spring WebSocket + STOMP
- Spring Scheduler (@Scheduled)
- Snowflake JDBC
- SockJS + STOMP.js (frontend)

## Tabela monitorada no Snowflake
- Tabela: PRODUCT
- Campos relevantes: ID, NAME, STOCK_QUANTITY

## Regra de negócio dos alertas
- Verde:    estoque > 30
- Amarelo:  estoque entre 10 e 30
- Vermelho: estoque < 10
- Limites configuráveis via application.properties

## Estrutura de pacotes definida
com.exemplo.stockmonitor/
├── config/WebSocketConfig.java
├── model/StockAlert.java
├── repository/ProductRepository.java
├── service/StockAlertService.java
├── scheduler/StockScheduler.java
├── publisher/WebSocketPublisher.java
└── StockMonitorApplication.java
src/main/resources/static/index.html  ← dashboard HTML

## Regras do projeto
- application-dev.properties NÃO sobe pro Git (credenciais Snowflake)
- Limites de alerta devem usar @ConfigurationProperties
- WebSocket endpoint: /ws com SockJS
- Tópico STOMP: /topic/stock
- Seguir boas práticas: separação em camadas, Lombok, sem lógica no Controller