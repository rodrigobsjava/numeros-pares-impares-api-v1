# 🔢 Números Pares e Ímpares API — v1

API desenvolvida em **Java 17 + Spring Boot 3**, com arquitetura **DDD (Domain-Driven Design)** e metodologia **TDD (Test-Driven Development)**.  
O objetivo é receber uma lista de números e separar em **pares** e **ímpares**, retornando o resultado em JSON.

**✨ Versão Otimizada:** Aplicação robusta, performática e com alta tecnologia, incluindo documentação OpenAPI, métricas, monitoramento e tratamento de erros centralizado.

---

## 🧠 Objetivo do Projeto

Praticar os fundamentos de:
- Arquitetura em camadas (Domain, Application, Infrastructure)
- Desenvolvimento orientado a testes (TDD)
- Estrutura limpa e escalável (DDD aplicado)
- Uso de DTOs e `MockMvc` para testes de controller
- **Performance otimizada com Stream API**
- **Validação robusta com Bean Validation**
- **Monitoramento com Actuator e Micrometer**
- **Documentação automática com OpenAPI/Swagger**

---

## 🚀 Tecnologias Utilizadas

### Core
- **Java 17**
- **Spring Boot 3.4.11**
- **Maven**

### Testes
- **JUnit 5**
- **Mockito**
- **Spring Web (MockMvc)**

### Novas Funcionalidades
- **Bean Validation** - Validação de entrada robusta
- **Spring Actuator** - Monitoramento e health checks
- **Micrometer** - Métricas de performance
- **OpenAPI 3 / Swagger** - Documentação interativa da API
- **Docker** - Containerização para deploy

---

## 🗂️ Estrutura do Projeto

```
numeros-pares-impares-api-v1/
├── src/main/java/com/rodrigobsjava/
│ ├── NumerosParesImparesApiV1Application.java
│ ├── domain/
│ │ └── SeparadorService.java
│ ├── application/
│ │ └── SepararNumerosUseCase.java
│ └── infrastructure/
│   ├── config/
│   │ └── OpenApiConfig.java
│   └── web/
│     ├── exception/
│     │ └── GlobalExceptionHandler.java
│     ├── NumerosController.java
│     └── dto/
│       ├── NumerosRequest.java
│       └── NumerosResponse.java
└── src/test/java/com/rodrigobsjava/
  ├── domain/SeparadorServiceTest.java
  ├── application/SepararNumerosUseCaseTest.java
  └── infrastructure/web/NumerosControllerTest.java
```

---

## 📡 Endpoints Disponíveis

### **POST** `/api/numeros`
Separa números em pares e ímpares.

**Request Body:**
```json
{
  "numeros": [1, 2, 3, 4, 5, 6]
}
```

**Response Body (200 OK):**
```json
{
  "pares": [2, 4, 6],
  "impares": [1, 3, 5]
}
```

**Validações:**
- Lista não pode ser nula ou vazia
- Máximo de 10.000 números por requisição
- Números nulos são automaticamente ignorados

### **GET** `/swagger-ui.html`
Interface Swagger para documentação e testes interativos da API.

### **GET** `/api-docs`
Documentação OpenAPI em formato JSON.

### **GET** `/actuator/health`
Health check da aplicação.

### **GET** `/actuator/metrics`
Métricas da aplicação (requisições, tempo de processamento, etc.).

---

## 🚀 Como Executar

### Desenvolvimento Local

```bash
# Executar a aplicação
mvn spring-boot:run

# Executar testes
mvn clean test

# Executar com perfil de produção
SPRING_PROFILES_ACTIVE=prod mvn spring-boot:run
```

A aplicação estará disponível em: `http://localhost:8080`

### Docker

```bash
# Build da imagem
docker build -t numeros-api .

# Executar container
docker run -p 8080:8080 numeros-api

# Ou usar docker-compose
docker-compose up
```

---

## 📊 Melhorias Implementadas

### ⚡ Performance
- **Stream API otimizada**: Processamento em uma única passada usando `partitioningBy`
- **Código funcional**: Redução de loops e código mais eficiente
- **Métricas de tempo**: Monitoramento do tempo de processamento

### 🛡️ Robustez
- **Validação Bean Validation**: Validação automática de entrada
- **Tratamento de erros centralizado**: `GlobalExceptionHandler` com respostas padronizadas
- **Logging estruturado**: Logs informativos em todos os níveis
- **Limites de segurança**: Proteção contra listas muito grandes

### 📚 Documentação
- **OpenAPI/Swagger**: Documentação interativa e automática
- **Anotações descritivas**: Documentação inline no código
- **Exemplos de uso**: Exemplos na documentação da API

### 📈 Monitoramento
- **Spring Actuator**: Health checks e métricas
- **Micrometer**: Métricas customizadas (requisições, números processados, tempo)
- **Prometheus**: Exportação de métricas para Prometheus
- **Perfis de ambiente**: Configurações separadas para dev e prod

### 🐳 DevOps
- **Docker**: Containerização pronta para produção
- **Docker Compose**: Orquestração simplificada
- **Multi-stage build**: Imagens otimizadas

---

## 🧪 Execução de Testes

```bash
# Todos os testes
mvn clean test
```

---

## 📖 Documentação da API

Após iniciar a aplicação, acesse:
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/api-docs
- **Health Check**: http://localhost:8080/actuator/health
- **Métricas**: http://localhost:8080/actuator/metrics

---

### 🧑‍💻 Autor

**Rodrigo Barbosa de Sousa**  
📍 Manaus - AM, Brasil

🔗 [LinkedIn](https://www.linkedin.com/in/rodrigo-java/)  
💻 [GitHub](https://github.com/rodrigobsjava)

---

### 🧾 Licença

Este projeto é distribuído sob a licença MIT.
