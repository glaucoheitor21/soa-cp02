# Checkpoint 2 – API REST com Spring Boot

## Descrição

API REST desenvolvida com Spring Boot para gerenciamento de pedidos de clientes, como parte do Checkpoint 2 da disciplina de Arquitetura SOA e Web Services da FIAP.

A aplicação permite realizar operações completas de CRUD (Create, Read, Update, Delete) sobre pedidos, utilizando banco de dados H2 em memória.

---

## Tecnologias Utilizadas

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Validation
- H2 Database
- Lombok
- Gradle

---

## Estrutura do Projeto

```
src/main/java/br/com/fiap/checkpoint2/
├── controller/
│   └── PedidoController.java
├── model/
│   └── Pedido.java
├── repository/
│   └── PedidoRepository.java
└── service/
    └── PedidoService.java
```

---

## Endpoints

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/pedidos` | Lista todos os pedidos |
| GET | `/pedidos/{id}` | Busca um pedido por ID |
| POST | `/pedidos` | Cria um novo pedido |
| PUT | `/pedidos/{id}` | Atualiza um pedido existente |
| DELETE | `/pedidos/{id}` | Remove um pedido |

---

## Exemplo de Body (POST / PUT)

```json
{
    "clienteNome": "João Silva",
    "valorTotal": 150.00
}
```

> Os campos `id` e `dataPedido` são preenchidos automaticamente pela aplicação.

---

## Como Executar

1. Clone o repositório
2. Abra o projeto no IntelliJ IDEA
3. Execute a classe principal `Checkpoint2Application.java`
4. Acesse a API em `http://localhost:8080`
5. Acesse o console do H2 em `http://localhost:8080/h2-console`
   - JDBC URL: `jdbc:h2:mem:checkpoint2db`
   - Username: `sa`
   - Password: *(deixar em branco)*

---

## Grupo / Integrantes

| Nome                     | RM     |
|--------------------------|--------|
| Glauco Heitor Gonçalves  | 555978 |
| Pedro Henrique Junqueira | 556278 |
|                          |        |
|                          |        |
|                          |        |

---

## Disciplina

- **Curso:** Análise e Desenvolvimento de Sistemas – FIAP
- **Disciplina:** Arquitetura SOA e Web Services
- **Professor:** Carlos Eduardo Machado de Oliveira
