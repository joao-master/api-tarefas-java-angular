# Tarefas — Java + Angular

Lista de tarefas com API em Java (Spring Boot) e tela em Angular: criar, listar, concluir, reabrir e apagar.

Fiz esse projeto para estudar Java e Angular, que são novos para mim. Eu já tinha feito uma API de tarefas em C# e um painel em React; aqui a ideia é a mesma, mudando a tecnologia para aprender como cada uma trabalha. O código está comentado em português para eu conseguir reler e entender parte a parte.

## O que precisa instalar

- **Java 17 ou mais novo** (JDK). Confira com `java -version`.
- **Maven**, para rodar o backend. Confira com `mvn -version`.
- **Node 20.19 ou mais novo** (ou 22.12+), para o front. Confira com `node --version`.

No Mac, com Homebrew: `brew install openjdk@17 maven` (e o Node, se ainda não tiver).

## Como rodar

São duas partes, cada uma num terminal. Rode o backend primeiro.

Backend (porta 8080):

```bash
cd backend
mvn spring-boot:run
```

Front (porta 4200):

```bash
cd frontend
npm install
npm start
```

Depois abra http://localhost:4200.

O banco é o H2 em memória: não precisa instalar banco nenhum, mas as tarefas somem quando o backend para. Para ver a tabela no navegador, abra http://localhost:8080/h2-console e use a JDBC URL `jdbc:h2:mem:tarefasdb`, usuário `sa` e senha vazia.

Para rodar os testes do backend:

```bash
cd backend
mvn test
```

## Rotas da API

- `GET /tarefas` — lista todas
- `GET /tarefas/{id}` — uma tarefa (404 se não existir)
- `POST /tarefas` — cria, com `{ "titulo": "...", "descricao": "..." }` (título vazio retorna 400)
- `PUT /tarefas/{id}` — atualiza título, descrição e `concluida`
- `DELETE /tarefas/{id}` — apaga (404 se não existir)

## Como o código está organizado

Backend (`backend/`, Spring Boot 3.3.5, Java 17):

- `pom.xml` — versão do Java, do Spring e as bibliotecas. É o `package.json` do Java.
- `src/main/java/com/joaobastos/tarefas/TarefasApplication.java` — ponto de entrada.
- `.../model/Tarefa.java` — a tarefa. A classe vira a tabela no banco.
- `.../repository/TarefaRepository.java` — acesso ao banco, com os métodos prontos do Spring Data JPA.
- `.../controller/TarefaController.java` — as rotas `/tarefas`.
- `src/main/resources/application.properties` — porta, banco e console do H2.
- `src/test/java/.../TarefaControllerTest.java` — testes das rotas.

Front (`frontend/`, Angular 20):

- `src/app/app.component.ts` / `.html` / `.css` — a tela: lógica, HTML e visual.
- `src/app/tarefa.service.ts` — toda a conversa com a API, separada da tela.
- `src/app/tarefa.model.ts` — o formato da tarefa em TypeScript.
- `src/app/app.config.ts` — configuração geral (libera as chamadas HTTP).
- `src/environments/environment.ts` — endereço da API.
- `src/main.ts` — ponto de entrada.

## O que eu aprendo com esse projeto

- Como uma API Spring Boot se organiza em controller, repository e model.
- Validação de campos com anotações (`@NotBlank`) e respostas 201, 204, 400 e 404.
- JPA criando a tabela a partir da classe, sem escrever SQL no básico.
- CORS: por que o navegador bloqueia front e API em portas diferentes e como liberar.
- Componente standalone no Angular, ligação de formulário com `[(ngModel)]`, repetição com `*ngFor` e condição com `*ngIf`.
- Service no Angular chamando a API com HttpClient e recebendo a resposta com `subscribe`.

## Próximos passos que quero fazer

- Trocar o H2 em memória por um banco de verdade (PostgreSQL ou SQLite) para as tarefas não sumirem.
- Adicionar busca e filtro na tela, igual ao painel em React.
- Editar o título de uma tarefa que já existe.
