# Mapa mental — curso inteiro

```mermaid
mindmap
  root((StreamVerse<br/>3 dias))
    Dia1 API
      Spring Boot
      5 endpoints
      GET POST PUT DELETE
      Thunder Client
      Sem banco
    Dia2 Banco
      Supabase PostgreSQL
      Camadas
        model
        repository
        service
        controller
      Status HTTP
        200 201 204 404
    Dia3 Produto
      Video ManyToOne
      Dados de exemplo
      Front do site
      CrossOrigin CORS
      Filtro genero
      GitHub
```

---

## Versão em desenho de texto

```
                         STREAMVERSE
                              |
         +--------------------+--------------------+
         |                    |                    |
      DIA 1                DIA 2                DIA 3
    "a porta"           "o estoque"          "a loja"
         |                    |                    |
   API responde          grava no banco       site + videos
   frases/JSON           camadas              CORS + filtro
```

### Frases para lembrar

| Dia | Frase |
|-----|--------|
| 1 | **API = endereço + recurso + verbo** |
| 2 | **Controller → Service → Repository → Banco** |
| 3 | **Vídeo pertence a um Conteúdo** (`@ManyToOne`) |
