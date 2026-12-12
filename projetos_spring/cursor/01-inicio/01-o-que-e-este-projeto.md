# O que é este projeto?

## Em português simples

Imagine um app tipo Netflix. Alguém precisa guardar e consultar filmes/séries.

Você não vai fazer a tela agora. Você vai fazer o **cérebro no servidor**: a **API**.

Outros programas (app, site, Postman, Thunder Client) mandam um pedido HTTP, e a sua API responde.

```
Você (Postman / REST Client)
        |
        |  "Me lista os conteúdos"
        v
   StreamVerse (Spring Boot)
        |
        |  "Listando os Conteudos aqui..."
        v
Você vê a resposta
```

---

## Nome do projeto

- **StreamVerse** → universo de streaming (filmes, séries, animes)
- Pacote Java: `br.com.academiadosdevs.streamverse`
- Curso: **Primeira API Spring** — Academia dos Devs

---

## O que o Dia 1 da live pediu

Cinco “portas” (endpoints) para conteúdos:

1. **GET** `/conteudos` — listar todos  
2. **GET** `/conteudos/{id}` — buscar um pelo id  
3. **POST** `/conteudos` — cadastrar  
4. **PUT** `/conteudos/{id}` — atualizar  
5. **DELETE** `/conteudos/{id}` — excluir  

No Dia 1, a maioria só **devolve uma frase** (ou o JSON de volta). Ainda **não** grava em banco. Isso vem depois (JPA + PostgreSQL).

---

## Analogia do dia a dia

| Ideia | Na vida real | No projeto |
|-------|--------------|------------|
| API | Garçom do restaurante | Spring Boot + Controller |
| Endpoint | Prato do cardápio | `/conteudos`, `/conteudos/1` |
| Verbo HTTP | Pedir, entregar, trocar, cancelar | GET, POST, PUT, DELETE |
| JSON | Pedido escrito no papel | `{ "id": 1, "titulo": "Vingadores" }` |
| Classe `Conteudo` | Ficha do filme | id + título |

---

## Próximo arquivo

→ [02-mapa-das-pastas.md](02-mapa-das-pastas.md)
