# Front + CORS

## Front

Site pronto (catálogo, player, painel).  
Ele **não** guarda dados: tudo vem da sua API (`localhost:8080`).

Rode com a extensão **Live Server** (porta tipicamente 5500).

## CORS

Navegador bloqueia página da 5500 chamar API na 8080,  
a não ser que a API libere com:

```java
@CrossOrigin
```

nos controllers.
