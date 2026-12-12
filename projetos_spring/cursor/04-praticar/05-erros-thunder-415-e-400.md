# Erros comuns no Thunder: 415 e 400

## POST → 415 Unsupported Media Type

### O que significa

O Spring recebeu o pedido, mas **não aceitou o tipo do conteúdo** (media type).

Em português: “você mandou o corpo num formato que eu não esperava.”

### Causa mais comum na aula

No Thunder Client, o body está em JSON, mas **faltou o header**:

```http
Content-Type: application/json
```

Sem isso, o Thunder pode mandar `text/plain` (ou outro tipo).  
Se o método usa `@RequestBody Conteudo`, o Spring exige JSON → **415**.

### Como corrigir no Thunder

1. Método: **POST**
2. URL: `http://localhost:8080/conteudos` (sem `/id`)
3. Aba **Headers**:  
   - Name: `Content-Type`  
   - Value: `application/json`
4. Aba **Body** → tipo **JSON**:

```json
{
  "id": 1,
  "titulo": "Vingadores"
}
```

### Atenção no seu código atual

Hoje o POST **não** tem `@RequestBody`:

```java
public String cadastrar() { ... }
```

Nesse caso, o Spring muitas vezes **ignora o body** e responde 200 com a frase.  
O **415** aparece quando o método pede JSON (`@RequestBody Conteudo`) e o header está errado/ausente.

---

## PUT → 400 Bad Request em `/conteudos/conteudo`

### O que o path revela

O erro veio de:

```text
path: /conteudos/conteudo
```

O `{id}` da URL ficou a palavra **`conteudo`**, não um número.

Seu método espera:

```java
@PutMapping("/{id}")
public String atualizar(@PathVariable Long id, ...)
```

`Long id` precisa ser número (`1`, `50`, `105`…).

Spring tenta converter `"conteudo"` → `Long` → **não dá** → **400 Bad Request**.

### URL errada × URL certa

| Errado | Certo |
|--------|-------|
| `PUT /conteudos/conteudo` | `PUT /conteudos/1` |
| `PUT /conteudos/conteudos` | `PUT /conteudos/50` |

### Como corrigir no Thunder

1. Método: **PUT**
2. URL: `http://localhost:8080/conteudos/1` ← **número** no final
3. Header: `Content-Type: application/json`
4. Body JSON (quando o método receber `Conteudo`):

```json
{
  "id": 1,
  "titulo": "Vingadores - A origem"
}
```

### Detalhe do seu PUT hoje

```java
@RequestBody String conteudo
```

Aqui o body é tratado como **texto**, não como objeto `Conteudo`.  
Na live, o ideal é `@RequestBody Conteudo conteudo` + header JSON.

---

## Mini checklist Thunder (cole na parede)

- [ ] API está rodando (`mvnw spring-boot:run`)
- [ ] Verbo certo (POST criar, PUT atualizar)
- [ ] URL: POST sem id; PUT/DELETE/GET-um **com número**
- [ ] Header `Content-Type: application/json` quando manda JSON
- [ ] Body no modo JSON (não Plain Text)
