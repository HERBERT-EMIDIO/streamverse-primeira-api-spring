# Spring Boot e anotações (@)

## O que é Spring Boot?

É um jeito **rápido** de criar aplicações Java.

Em vez de configurar tudo na mão, você:

1. Coloca dependências no `pom.xml`
2. Marca classes com **anotações** (`@Algo`)
3. Roda o `main`
4. O Spring “monta” o servidor sozinho

---

## Anotação = etiqueta

Uma anotação **não é um método**. É uma etiqueta que diz ao Spring:

> “Olha, trata esta classe / método de um jeito especial.”

---

## Anotações do seu projeto

### Na aplicação

| Anotação | Onde | O que faz |
|----------|------|-----------|
| `@SpringBootApplication` | `StreamverseApplication` | Liga o motor do Spring Boot |

### No controller

| Anotação | O que faz |
|----------|-----------|
| `@RestController` | Esta classe responde HTTP e devolve dados (não página HTML) |
| `@RequestMapping("/conteudos")` | Todo endpoint desta classe começa com `/conteudos` |
| `@GetMapping` | Responde GET |
| `@GetMapping("/{id}")` | GET com id na URL |
| `@PostMapping` | Responde POST |
| `@PutMapping("/{id}")` | Responde PUT |
| `@DeleteMapping("/{id}")` | Responde DELETE |
| `@PathVariable` | Pega o `{id}` da URL e joga no parâmetro do método |
| `@RequestBody` | Lê o JSON do corpo e monta um objeto Java |

---

## Exemplo mental

```
GET http://localhost:8080/conteudos/42
```

1. Spring vê `@RequestMapping("/conteudos")`
2. Vê `@GetMapping("/{id}")`
3. Chama `buscarPorId`
4. `@PathVariable Long id` → `id = 42`
5. Método devolve uma `String`
6. Você vê a frase no navegador / REST Client

---

## pom.xml (visão simples)

O `pom.xml` é a lista de compras.

No seu projeto (e no curso):

- **webmvc** → preciso de API HTTP → **ligado**
- **JPA + PostgreSQL** → banco de dados → **comentado** por enquanto

Por quê? Se deixar JPA/PostgreSQL ativos sem configurar o banco, a aplicação **quebra ao subir**. Na live eles comentaram isso de propósito.

---

## Próximo

→ [03-glossario.md](03-glossario.md)
