# Exercícios (faça no seu ritmo)

> Dica do professor: altere o código em `streamverse` só quando você entender o porquê.  
> Se quiser guardar uma cópia “antes”, use git ou um zip.

---

## Nível 1 — só observar

1. Suba a API e chame `GET /conteudos`.  
   O que aparece? Por quê?

2. Chame `GET /conteudos/7` e depois `GET /conteudos/200`.  
   A mensagem muda? Qual linha do `if` decide isso?

3. Abra o `Conteudo.java` e diga, em voz alta:  
   “Um Conteudo tem ___ e ___.”

---

## Nível 2 — completar o Dia 1 (meta do curso)

Faça **um item por vez**, teste, depois o próximo.

### A) Melhorar o POST

Troque o cadastrar para receber e devolver `Conteudo`:

```java
@PostMapping
public Conteudo cadastrar(@RequestBody Conteudo conteudo) {
    return conteudo;
}
```

Teste com o JSON do arquivo `02-requisicoes-completas.http`.

Pergunta: por que a resposta veio em JSON e não em frase?

### B) Melhorar o PUT

Use `@RequestBody Conteudo conteudo` e devolva uma frase com `conteudo.getTitulo()`.

### C) Criar o DELETE

```java
@DeleteMapping("/{id}")
public String excluir(@PathVariable Long id) {
    return "Excluindo conteúdo id = " + id;
}
```

Não esqueça o `import` do `DeleteMapping`.

---

## Nível 3 — pensar um pouco além

1. Por que o GET de listar ainda não mostra uma lista de filmes de verdade?  
2. Se duas pessoas cadastrarem ao mesmo tempo, o Dia 1 “salva” os dois? Por quê?  
3. Qual a diferença entre `@PathVariable` e `@RequestBody`?

Respostas curtas estão em [04-respostas.md](04-respostas.md) — só abra depois de tentar.
