# Missão: filtro por gênero

O front chama:

```http
GET /conteudos?genero=Aventura
```

Sem o filtro, a API devolve **tudo** (não quebra, só não filtra).  
São poucas mudanças em repository / service / controller.
