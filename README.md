# API de Transações Financeiras

## 📖 Descrição

Esta é uma API REST desenvolvida em Java com Spring Boot para o gerenciamento de transações financeiras. O sistema permite a criação e exclusão de transações, além de fornecer estatísticas em tempo real sobre as operações realizadas nos últimos 60 segundos.

O projeto foi construído com foco em eficiência e boas práticas de desenvolvimento, utilizando uma arquitetura em camadas (Controller, Service, Repository) e validações robustas para garantir a integridade dos dados. Todas as transações são armazenadas em memória enquanto a aplicação está em execução.

Este projeto foi desenvolvido como uma solução para o desafio proposto no repositório [feltex/desafio-itau-backend](https://github.com/feltex/desafio-itau-backend).

## 🛠️ Tecnologias Utilizadas

- **Java 21**
- **Spring Boot 3.5.6**
- **Apache Maven**
- **Spring Web:** Para a construção dos endpoints REST.
- **Spring Boot DevTools:** Para agilizar o desenvolvimento com live reload.
- **Spring Boot Validation:** Para validação declarativa dos dados de entrada, incluindo uma validação customizada.

## ✨ Funcionalidades

- **Criação de Transações:** Permite o registo de novas transações financeiras.
- **Exclusão de Transações:** Apaga todas as transações registadas.
- **Estatísticas em Tempo Real:** Calcula e retorna as estatísticas (soma, média, valor máximo, valor mínimo e quantidade) referentes a todas as transações ocorridas nos últimos 60 segundos.
- **Validação de Dados:** Garante que as transações enviadas sigam as regras de negócio predefinidas, como valores positivos e datas no passado.

## 🚀 Endpoints da API

A seguir estão detalhados os endpoints disponíveis na aplicação.

---

### Transações

#### `POST /transacao`

Regista uma nova transação no sistema.

- **Corpo da Requisição (JSON):**
  ```json
  {
      "valor": 12.3,
      "dataHora": "2025-09-24T20:30:00.000Z"
  }
  ```

- **Regras de Validação:**
  - `valor`: Deve ser um número positivo e não pode ser nulo.
  - `dataHora`: Deve ser uma data no passado ou presente e não pode ser nula.

- **Respostas de Sucesso:**
  - `201 Created`: Retorna a transação salva no corpo da resposta caso os dados sejam válidos.

- **Respostas de Erro:**
  - `400 Bad Request`: Retorna uma mensagem de erro detalhada se alguma regra de validação for violada (ex: valor negativo, data nula, data no futuro).

---

#### `DELETE /transacao`

Exclui todas as transações armazenadas na memória.

- **Corpo da Requisição:** Nenhum.

- **Respostas de Sucesso:**
  - `200 OK`: Retorna um corpo vazio indicando que a operação foi bem-sucedida.

---

### Estatísticas

#### `GET /estatistica`

Retorna as estatísticas consolidadas de todas as transações realizadas nos últimos 60 segundos.

- **Corpo da Requisição:** Nenhum.

- **Resposta de Sucesso:**
  - `200 OK`: Retorna um objeto JSON com as estatísticas calculadas.
  - **Exemplo de Resposta (JSON):**
    ```json
    {
        "count": 5.0,
        "sum": 525.50,
        "avg": 105.10,
        "min": 20.0,
        "max": 250.0
    }
    ```

## ⚙️ Como Executar o Projeto

1.  **Pré-requisitos:**
    - Java JDK 21 ou superior.
    - Apache Maven.

2.  **Clone o repositório:**
    ```sh
    git clone https://github.com/franciscomaath/api-transacao/
    cd api-transacao
    ```

3.  **Execute a aplicação:**
    Utilize o Maven Wrapper para iniciar o servidor.
    ```sh
    ./mvnw spring-boot:run
    ```

A API estará disponível em `http://localhost:8080`.
      "valor": 12.3,
      "dataHora": "2025-09-24T20:30:00.000Z"
  }
