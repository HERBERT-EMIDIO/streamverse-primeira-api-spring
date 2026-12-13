# Status HTTP que o Dia 2 ensina

| Código | Nome | Quando |
|--------|------|--------|
| **200** | OK | Deu certo e tem corpo (GET, PUT) |
| **201** | Created | Criou algo (POST) |
| **204** | No Content | Deu certo e **não** devolve corpo (DELETE) |
| **404** | Not Found | Id não existe |

No código isso aparece com `ResponseEntity`:

```java
return ResponseEntity.status(HttpStatus.CREATED).body(salvo);  // 201
return ResponseEntity.notFound().build();                      // 404
return ResponseEntity.noContent().build();                     // 204
```

## Próximo

→ [08-testar.md](08-testar.md)
