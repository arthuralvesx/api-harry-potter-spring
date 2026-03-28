# 🧙‍♂️ API Harry Potter - Spring Boot

## 📌 Sobre o Projeto

Esta aplicação é uma API REST desenvolvida com **Spring Boot** que consome uma API externa de personagens do universo Harry Potter.

O objetivo do projeto é demonstrar o consumo de APIs externas utilizando o método **GET**, aplicando boas práticas de arquitetura em camadas.

---

## 🚀 Tecnologias Utilizadas

* Java 17+
* Spring Boot
* Spring Web
* RestTemplate
* Maven

---

## 🌐 API Externa

A aplicação consome a seguinte API:

```
https://hp-api.onrender.com/api/characters
```

---

## 📂 Estrutura do Projeto

```
controller/
service/
client/
model/
```

---

## 🔥 Funcionalidades

### ✅ Listar todos os personagens

```
GET /api/personagens/harryPotter
```

Retorna todos os personagens da API externa.

---

### 🔎 Buscar personagem por nome

```
GET /api/personagens/busca/nome?nome=Harry Potter
```

#### Parâmetro:

* `nome`: Nome do personagem

#### Respostas:

* `200 OK` → Personagem encontrado
* `404 Not Found` → Personagem não encontrado

---

## 🔄 Fluxo da Aplicação

1. O cliente faz uma requisição HTTP
2. O Controller recebe a requisição
3. O Service processa a lógica
4. O Client consome a API externa
5. A resposta retorna ao cliente

---

## 🧠 Conceitos Aplicados

* Consumo de API externa
* Arquitetura em camadas (Controller, Service, Client)
* Uso de DTO (Data Transfer Object)
* Tratamento de resposta HTTP com ResponseEntity
* Stream API para filtragem de dados

---

## ▶️ Como Executar o Projeto

```bash
# Clonar repositório
git clone https://github.com/arthuralvesx/api-harry-potter-spring

# Entrar na pasta
cd api-harry-potter-spring

# Rodar aplicação
./mvnw spring-boot:run
```

A aplicação estará disponível em:

```
http://localhost:8080
```

---

## 👨‍💻 Autor

Arthur Alves
Desenvolvedor em formação 🚀
