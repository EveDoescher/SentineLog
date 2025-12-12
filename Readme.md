# SentinelLog - Centralized Log Ingestion API

> API de alta performance para ingestão, processamento e monitoramento de logs distribuídos em arquitetura de microsserviços.

![Java](https://img.shields.io/badge/Java-21%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.4-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![RabbitMQ](https://img.shields.io/badge/RabbitMQ-Messaging-FF6600?style=for-the-badge&logo=rabbitmq&logoColor=white)
![MongoDB](https://img.shields.io/badge/MongoDB-Database-47A248?style=for-the-badge&logo=mongodb&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-Container-2496ED?style=for-the-badge&logo=docker&logoColor=white)

## Sobre o Projeto

O **SentinelLog** é uma solução backend desenhada para resolver o problema de descentralização de logs. Ele atua como um "Hub" central, recebendo eventos de múltiplos microsserviços via API REST, enfileirando-os para processamento assíncrono e armazenando-os para auditoria.

O sistema possui inteligência para detectar níveis de severidade crítica (`ERROR`) em ambientes produtivos (`PROD`) e disparar alertas em tempo real.

## Arquitetura e Resiliência

O projeto segue uma arquitetura orientada a eventos (Event-Driven) com foco em tolerância a falhas:

1.  **API Gateway:** Valida e autentica via API Key.
2.  **RabbitMQ (Buffer):** Garante que picos de tráfego não derrubem o banco.
3.  **Dead Letter Queue (DLQ):** Implementação de filas de reprocessamento. Se um log falhar ao ser processado (ex: erro de parse), ele é movido para a DLQ (`logs.ingestion.dlq`) para análise posterior, garantindo **zero perda de dados**.

![RabbitMQ Queues e DLQ](docs/rabbitmq-queues.png)
*Visualização da topologia de filas no RabbitMQ, evidenciando a criação automática da Dead Letter Queue.*

## Performance Benchmarks

O sistema foi submetido a testes de carga utilizando **k6**, simulando 50 usuários simultâneos (Virtual Users) em ambiente Docker.

**Resultados Alcançados (Ambiente Local):**
* **Throughput:** ~196 Requisições por Segundo (RPS).
* **Latência (p95):** 32.9ms (95% das requisições respondidas em menos de 33ms).
* **Taxa de Erro:** 0.00% (Resiliência total sob estresse).

### Evidências do Teste

**1. Resultado do k6 (Terminal)**
Comprova a estabilidade do sistema com 0% de falhas durante o pico de carga.
![Benchmark k6](docs/k6-benchmark.png)

**2. Monitoramento RabbitMQ (Carga)**
Demonstra o comportamento do Broker absorvendo o pico de entrada (Publish) e entregando para o consumidor (Ack) sem engasgos.
![RabbitMQ Traffic](docs/rabbitmq-traffic.png)

## Tecnologias e Padrões

* **Java 21 LTS & Spring Boot 4:** Core da aplicação utilizando `Records` para DTOs imutáveis.
* **RabbitMQ:** Mensageria para desacoplamento e processamento assíncrono.
* **MongoDB:** Banco NoSQL para armazenamento flexível de logs.
* **Resiliência:** Implementação de **Dead Letter Queue (DLQ)** e **Retry Policy**.
* **Segurança:** Filtro customizado de autenticação via `x-api-key`.
* **Observabilidade:** Spring Actuator configurado para Health Checks.
* **Documentação:** Swagger UI (OpenAPI 3.0).
* **Testes:** JUnit 5, Mockito e k6 (Load Testing).

## Configuração (.env)

Por questões de segurança, as credenciais não são versionadas. Um arquivo de modelo está disponível na raiz do projeto.

1. Duplique o arquivo `.env.example`.
2. Renomeie a cópia para `.env`.
3. Preencha as variáveis com suas credenciais locais:

```env
# Exemplo de configuração
SENTINEL_API_KEY=minha_senha_secreta

MONGO_HOST=sentinel_mongodb
MONGO_USER=admin
MONGO_PASS=secret

RABBITMQ_HOST=sentinel_rabbitmq
RABBITMQ_USER=guest
RABBITMQ_PASS=guest

MAIL_HOST=sandbox.smtp.mailtrap.io
MAIL_PORT=587
MAIL_USERNAME=seu_usuario
MAIL_PASSWORD=sua_senha
```

## Como Rodar (Docker)

O projeto é totalmente containerizado. Para subir a infraestrutura completa (API + Banco + Fila):

1.  Clone o repositório.
2.  Crie um arquivo `.env` na raiz com as credenciais como descrito acima.
3.  Execute o comando:

```bash
docker-compose up -d --build