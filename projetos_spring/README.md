# StreamVerse — Primeira API Spring

Estudos da **Academia dos Devs**: construção da primeira API REST com Spring Boot.

## O que tem neste repositório

| Pasta | Conteúdo |
|-------|----------|
| `streamverse/` | Projeto Spring Boot (endpoints de `/conteudos`) |
| `cursor/` | Caderno de estudos (conceitos, código explicado, Git, exercícios) |

## Tecnologias

- Java 17  
- Spring Boot (Web MVC)  
- Maven Wrapper  

## Como rodar

```powershell
cd streamverse
.\mvnw spring-boot:run
```

API em: `http://localhost:8080`

Testes: abra `streamverse/requisicoes.http` (REST Client) ou use Thunder Client / Postman.

## Endpoints (Dia 1)

| Método | URL | Ação |
|--------|-----|------|
| GET | `/conteudos` | Listar |
| GET | `/conteudos/{id}` | Buscar por id |
| POST | `/conteudos` | Cadastrar |
| PUT | `/conteudos/{id}` | Atualizar |
| DELETE | `/conteudos/{id}` | Excluir |

## Material de estudo

Comece por [`cursor/README.md`](cursor/README.md).  
Git/GitHub: [`cursor/06-git/README.md`](cursor/06-git/README.md).

## Autor

Herbert Emidio — estudos e prática de API com Spring.
