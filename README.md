## 📄 `README.md`

```markdown
# 📚 CRUD de Alunos - Spring Boot (Lista em Memória)

Este é um projeto de exemplo desenvolvido com **Spring Boot**, utilizando arquitetura **MVC** e operações **CRUD** sobre uma lista de alunos mantida **em memória** (sem banco de dados).

---

## 🚀 Tecnologias Utilizadas

- Java 17
- Spring Boot 3.x
- Spring Web
- Maven
- VS Code / IntelliJ (IDE)
- Git & GitHub

---

## 🧱 Estrutura do Projeto

```

src/
└── main/
└── java/
└── com/
└── exemplo/
└── demo/
├── controller/
│   └── AlunoController.java
├── model/
│   └── Aluno.java
├── service/
│   └── AlunoService.java
└── DemoApplication.java

```

---

## 📌 Funcionalidades

- ✅ Cadastrar novo aluno
- ✅ Listar todos os alunos
- ✅ Buscar aluno por ID
- ✅ Atualizar dados de um aluno
- ✅ Remover aluno

---

## 🔁 Endpoints da API

| Método | Endpoint         | Descrição                 |
|--------|------------------|---------------------------|
| GET    | `/alunos`        | Lista todos os alunos     |
| GET    | `/alunos/{id}`   | Busca aluno por ID        |
| POST   | `/alunos`        | Cadastra novo aluno       |
| PUT    | `/alunos/{id}`   | Atualiza dados do aluno   |
| DELETE | `/alunos/{id}`   | Remove aluno por ID       |

---

## 📦 Exemplo de Requisição (JSON)

### ➕ Criar Aluno (POST)

```

POST /alunos
Content-Type: application/json

{
"nome": "João da Silva",
"curso": "Engenharia"
}

```

### ✏️ Atualizar Aluno (PUT)

```

PUT /alunos/1
Content-Type: application/json

{
"nome": "João Silva",
"curso": "Matemática"
}

````

---

## ▶️ Como Executar

1. Clone o projeto:

```bash
git clone https://github.com/seu-usuario/seu-repositorio.git
cd RenataGabrielle/Crud_Lista
````

2. Execute o projeto:

```bash
./mvnw spring-boot:run
```

> O servidor estará disponível em: `http://localhost:8080`

---

## 📌 Observações

* Os dados são armazenados em memória, ou seja, **são perdidos ao reiniciar** a aplicação.
* Projeto simples, ideal para fins didáticos e práticas iniciais com Spring Boot.



Se quiser, posso gerar esse `README.md` automaticamente e anexar para você baixar. Deseja isso?
```
# Crud_Lista
