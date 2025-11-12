# 🔢 Números Pares e Ímpares API — v1

API desenvolvida em **Java 17 + Spring Boot 3**, com arquitetura **DDD (Domain-Driven Design)** e metodologia **TDD (Test-Driven Development)**.  
O objetivo é receber uma lista de números e separar em **pares** e **ímpares**, retornando o resultado em JSON.

---

## 🧠 Objetivo do Projeto

Praticar os fundamentos de:
- Arquitetura em camadas (Domain, Application, Infrastructure)
- Desenvolvimento orientado a testes (TDD)
- Estrutura limpa e escalável (DDD aplicado)
- Uso de DTOs e `MockMvc` para testes de controller

---

## 🚀 Tecnologias Utilizadas

- **Java 17**
- **Spring Boot 3**
- **Maven**
- **JUnit 5**
- **Mockito**
- **Spring Web (MockMvc)**

---

## 🗂️ Estrutura do Projeto

```
numeros-pares-impares-api-v1/
├── src/main/java/com/rodrigobsjava/numerosapi/
│ ├── NumerosApiApplication.java
│ ├── domain/
│ │ └── SeparadorService.java
│ ├── application/
│ │ └── SepararNumerosUseCase.java
│ └── infrastructure/web/
│ ├── NumerosController.java
│ └── dto/
│ ├── NumerosRequest.java
│ └── NumerosResponse.java
└── src/test/java/com/rodrigobsjava/numerosapi/
├── domain/SeparadorServiceTest.java
├── application/SepararNumerosUseCaseTest.java
└── infrastructure/web/NumerosControllerTest.java
```


---

## 📡 Endpoint Principal

### **POST** `/api/numeros`

### 📥 Request Body
```json
{
  "numeros": [1, 2, 3, 4, 5, 6]
}
```

### 📤 Response Body
```json
{
  "pares": [2, 4, 6],
  "impares": [1, 3, 5]
}
```

---
### 🧪 Execução de Testes
```bash
mvn clean test

```

---
### ▶️ Executar a Aplicação
```bash
mvn spring-boot:run
```

---

### 🧑‍💻 Autor

**Rodrigo Barbosa de Sousa**
📍 Manaus - AM, Brasil

🔗 [LinkedIn](https://www.linkedin.com/in/rodrigo-java/)

💻 [GitHub](https://github.com/rodrigobsjava)

---

### 🧾 Licença

Este projeto é distribuído sob a licença MIT.





