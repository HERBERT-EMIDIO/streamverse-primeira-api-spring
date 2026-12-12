# Arquivo: ConteudoController.java

Este é o **coração** do Dia 1. É aqui que a API “atende o telefone”.

Caminho:

`streamverse/src/main/java/br/com/academiadosdevs/streamverse/ConteudoController.java`

---

## Cabeçalho da classe

```java
@RequestMapping("/conteudos")
@RestController
public class ConteudoController {
```

- `@RestController` → esta classe fala HTTP e devolve dados  
- `@RequestMapping("/conteudos")` → base da URL = `/conteudos`

Tudo que vier abaixo começa com `http://localhost:8080/conteudos`.

---

## 1) Listar todos — GET `/conteudos`

```java
@GetMapping
public String listar() {
    return "Listando so Conteudos aqui...";
}
```

- Sem `/algo` depois → bate exatamente em `/conteudos`
- Só devolve texto (ainda não lista real)

**Teste:** `GET http://localhost:8080/conteudos`

---

## 2) Buscar por id — GET `/conteudos/{id}`

```java
@GetMapping("/{id}")
public String buscarPorId(@PathVariable Long id) {
    if(id <= 100) {
        return "Listando um conteudo especifico aqui...(< 100)" + id;
    } else {
        return "Listando um conteudo especifico aqui...(>100)" + id;
    }
}
```

O que está acontecendo:

1. URL: `/conteudos/50`
2. `{id}` vira `50`
3. `@PathVariable Long id` recebe `50`
4. O `if` só treina lógica (na live: menor que 100 / maior ou igual)

**Atenção:** a live usa `id < 100`. Você usa `id <= 100`. Os dois estão ok para treino; só mudam o limite do “se”.

**Teste:** `GET http://localhost:8080/conteudos/1`

---

## 3) Cadastrar — POST `/conteudos`

**Seu código hoje:**

```java
@PostMapping()
public String cadastrar() {
    return "Cadastrar conteudo (filmes e series ou animes) aqui...";
}
```

Isso já responde POST, mas **ainda não lê o JSON**.

**Versão do Dia 1 completo (curso):**

```java
@PostMapping
public Conteudo cadastrar(@RequestBody Conteudo conteudo) {
    return conteudo;
}
```

Diferença importante:

| Seu código | Meta do Dia 1 |
|------------|---------------|
| Não recebe body | Recebe JSON → `Conteudo` |
| Devolve `String` | Devolve o próprio `Conteudo` (vira JSON) |

---

## 4) Atualizar — PUT `/conteudos/{id}`

**Seu código:**

```java
@PutMapping("/{id}")
public String atualizar(@PathVariable Long id, @RequestBody String conteudo) {
    return "Atualizar conteudo (filmes e series ou animes) aqui...";
}
```

Você já entendeu:

- id vem da URL
- corpo vem no body

No curso, o body é `Conteudo` (não `String`), e o método usa `conteudo.getTitulo()`.

---

## 5) Excluir — DELETE `/conteudos/{id}`

**No seu projeto:** ainda **não tem**.

**No Dia 1 completo:**

```java
@DeleteMapping("/{id}")
public String excluir(@PathVariable Long id) {
    return "Excluindo conteúdo id = " + id;
}
```

---

## Resumo do que o Controller faz hoje

| Endpoint | Você tem? | Nível |
|----------|-----------|-------|
| GET listar | Sim | Texto fixo |
| GET por id | Sim | Texto + if |
| POST cadastrar | Parcial | Falta `@RequestBody Conteudo` |
| PUT atualizar | Parcial | Body ainda é `String` |
| DELETE excluir | Não | Falta criar |

Isso **não é erro**. É progresso natural. Você está no meio do Dia 1.

---

## Próximo

→ [04-pom-e-http.md](04-pom-e-http.md)
