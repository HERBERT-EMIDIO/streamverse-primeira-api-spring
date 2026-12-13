# Código do Dia 1 — Conteudo + Controller

## Arquivos (mesma pasta do Application)

```
streamverse/.../streamverse/
  StreamverseApplication.java
  Conteudo.java
  ConteudoController.java
```

## Conteudo

- `Long id`
- `String titulo`
- getters / setters (para o JSON funcionar)

## ConteudoController

Anotações principais:

- `@RestController`
- `@RequestMapping("/conteudos")`
- `@GetMapping` / `@PostMapping` / `@PutMapping` / `@DeleteMapping`
- `@PathVariable` · `@RequestBody`
