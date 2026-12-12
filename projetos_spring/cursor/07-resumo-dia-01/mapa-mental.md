# Mapa mental — Dia 01

```mermaid
mindmap
  root((Dia 01<br/>StreamVerse))
    Projeto
      Spring Initializr
      Java 17
      Web MVC ligado
      JPA e PostgreSQL comentados
    Peças
      StreamverseApplication
        liga o app
      Conteudo
        id + titulo
      ConteudoController
        5 endpoints
    API REST
      GET listar
      GET por id
      POST cadastrar
      PUT atualizar
      DELETE excluir
    Anotações
      RestController
      RequestMapping
      GetMapping PostMapping
      PutMapping DeleteMapping
      PathVariable
      RequestBody
    Testar
      Thunder Client
      requisicoes.http
      Content-Type JSON
      URL com número no PUT
```

---

## Versão em texto (se o diagrama não abrir)

```
                    DIA 01 — StreamVerse
                              |
        +---------------------+---------------------+
        |                     |                     |
     PROJETO               PEÇAS                  API
        |                     |                     |
  Initializr            Application            GET listar
  Web ligado            Conteudo               GET /{id}
  JPA comentado         Controller             POST
                                               PUT /{id}
                                               DELETE /{id}
                              |
                         TESTAR
                              |
                    Thunder + JSON header
                    PUT usa número na URL
```
