# StreamVerse API

Uma API de catálogo de filmes e séries, com os episódios de cada um.

## Tecnologias

- Java 17
- Spring Boot 4.2.0 (Spring Web MVC)
- Spring Data JPA
- PostgreSQL no Supabase

## Endpoints

### Conteúdos

| Método | Caminho | O que faz |
|---|---|---|
| GET | `/conteudos` | Lista todos os conteúdos |
| GET | `/conteudos?genero=Drama` | Lista só os conteúdos do gênero informado |
| GET | `/conteudos/{id}` | Busca um conteúdo pelo id (404 se não existir) |
| POST | `/conteudos` | Cadastra um conteúdo |
| PUT | `/conteudos/{id}` | Atualiza um conteúdo |
| DELETE | `/conteudos/{id}` | Exclui um conteúdo e os vídeos dele |

### Vídeos (episódios)

| Método | Caminho | O que faz |
|---|---|---|
| GET | `/conteudos/{id}/videos` | Lista os vídeos de um conteúdo, por temporada e número |
| POST | `/conteudos/{id}/videos` | Cadastra um vídeo nesse conteúdo (404 se o conteúdo não existir) |
| PUT | `/videos/{id}` | Atualiza um vídeo |
| DELETE | `/videos/{id}` | Exclui um vídeo |
| PUT | `/videos/{id}/progresso` | Salva até que segundo o vídeo foi assistido |

### Exemplo: cadastrar um conteúdo

`POST /conteudos`

```json
{
  "titulo": "Meu Filme",
  "descricao": "A descrição do filme.",
  "tipo": "FILME",
  "genero": "Drama",
  "urlCapa": "imagens/minha-capa.jpg",
  "urlBanner": "imagens/meu-banner.jpg"
}
```

O campo `tipo` aceita `FILME`, `SERIE` ou `ANIME`.

### Exemplo: cadastrar um vídeo

`POST /conteudos/1/videos`

```json
{
  "titulo": "Episódio 1",
  "temporada": 1,
  "numero": 1,
  "urlYoutube": "https://www.youtube.com/watch?v=ID_DO_VIDEO",
  "fimAberturaSegundos": 30
}
```

### Exemplo: salvar o progresso

`PUT /videos/1/progresso`

```json
{
  "segundosAssistidos": 120
}
```

## Como rodar

1. Clone o repositório.
2. Na raiz do projeto, ao lado do `pom.xml`, crie um arquivo `.env`. Use o `.env.example` como modelo:

   ```
   DB_URL=jdbc:postgresql://endereco_do_pooler:5432/postgres
   DB_USER=seu_usuario
   DB_PASSWORD=sua_senha_aqui
   ```

   Os valores vêm do seu projeto no Supabase. O `.env` está no `.gitignore` e nunca vai para o GitHub.
3. Rode a classe principal `StreamverseApplication`.
4. Acesse http://localhost:8080/conteudos

As tabelas são criadas sozinhas na primeira vez. Se o banco estiver vazio, a classe `DadosDeExemplo` cadastra conteúdos e vídeos de exemplo.

## Front

A tela do StreamVerse fica na pasta `streamverse-frontend`, ao lado deste projeto. Ela consome esta API.

- `index.html`: o catálogo, com filtro por gênero
- `assistir.html`: o player com os episódios
- `admin.html`: o painel para cadastrar, editar e excluir conteúdos e vídeos

Para abrir: com a API rodando, abra a pasta do front no VS Code e clique com o botão direito no `index.html`, **Open with Live Server**. O endereço da API fica em `js/api.js`.

## Estrutura de pastas

```
src/main/java/br/com/academiadosdevs/streamverse/
  controller/   recebe as requisições HTTP (ConteudoController, VideoController)
  service/      regras do negócio (ConteudoService, VideoService)
  repository/   acesso ao banco com Spring Data JPA
  model/        as entidades Conteudo e Video, e o enum TipoConteudo
  DadosDeExemplo.java   cadastra os dados de exemplo quando o banco está vazio
```

## Autor

[Seu nome]

Projeto feito no evento Primeira API com Spring, da Academia dos Devs.
