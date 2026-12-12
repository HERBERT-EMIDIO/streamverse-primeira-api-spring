# Comparação: seu código × Dia 1 completo

Este arquivo é um espelho. **Não altera** o projeto. Serve para você conferir.

---

## POST

### Você (hoje)

```java
@PostMapping()
public String cadastrar() {
    return "Cadastrar conteudo (filmes e series ou animes) aqui...";
}
```

### Meta Dia 1

```java
@PostMapping
public Conteudo cadastrar(@RequestBody Conteudo conteudo) {
    return conteudo;
}
```

---

## PUT

### Você (hoje)

```java
@PutMapping("/{id}")
public String atualizar(@PathVariable Long id, @RequestBody String conteudo) {
    return "Atualizar conteudo (filmes e series ou animes) aqui...";
}
```

### Meta Dia 1

```java
@PutMapping("/{id}")
public String atualizar(@PathVariable Long id, @RequestBody Conteudo conteudo) {
    String titulo = conteudo.getTitulo();
    return "Alterando um conteúdo novo para o titulo novo: " + titulo;
}
```

---

## DELETE

### Você (hoje)

Não existe ainda.

### Meta Dia 1

```java
@DeleteMapping("/{id}")
public String excluir(@PathVariable Long id) {
    return "Excluindo conteúdo id = " + id;
}
```

---

## GET por id (pequena diferença)

| Versão | Condição |
|--------|----------|
| Você | `id <= 100` |
| Live | `id < 100` |

Os dois servem para treinar. Escolha um e mantenha consistente com o teste.

---

## Controller completo do curso (referência)

Só para consulta. Cole no seu arquivo **só se quiser** fechar o Dia 1 de uma vez:

```java
package br.com.academiadosdevs.streamverse;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/conteudos")
@RestController
public class ConteudoController {

    @GetMapping
    public String listar() {
        return "Litando os conteudos aqui...";
    }

    @GetMapping("/{id}")
    public String buscarPorId(@PathVariable Long id) {
        if (id < 100) {
            return "Id menor que 100";
        } else {
            return "Id é igual a 100 ou maior";
        }
    }

    @PostMapping
    public Conteudo cadastrar(@RequestBody Conteudo conteudo) {
        return conteudo;
    }

    @PutMapping("/{id}")
    public String atualizar(@PathVariable Long id, @RequestBody Conteudo conteudo) {
        String titulo = conteudo.getTitulo();
        return "Alterando um conteúdo novo para o titulo novo: " + titulo;
    }

    @DeleteMapping("/{id}")
    public String excluir(@PathVariable Long id) {
        return "Excluindo conteúdo id = " + id;
    }
}
```

Fonte: material oficial da entrega “Código do Dia 1”.
