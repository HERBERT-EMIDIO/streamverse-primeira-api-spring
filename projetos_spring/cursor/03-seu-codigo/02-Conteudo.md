# Arquivo: Conteudo.java

Caminho real:

`streamverse/src/main/java/br/com/academiadosdevs/streamverse/Conteudo.java`

---

## O que é?

É o **modelo** do dado. Uma ficha de conteúdo.

Hoje tem só:

- `id` (Long) → número identificador  
- `titulo` (String) → nome do filme/série  

---

## Por que getters e setters?

O Spring (e o JSON) precisam **ler e escrever** os campos.

Exemplo:

```json
{ "id": 1, "titulo": "Vingadores" }
```

O Spring chama:

- `setId(1)`
- `setTitulo("Vingadores")`

E, na resposta, usa `getId()` e `getTitulo()` para montar o JSON de volta.

---

## Por que ainda não “salva” nada?

Porque no Dia 1 a classe `Conteudo` só **carrega o dado na memória da requisição**.

Ainda não existe:

- lista em memória persistente
- banco de dados
- Repository / JPA

Isso vem nas próximas etapas do curso.

---

## Como a live usa essa classe

No código oficial do Dia 1:

- `POST` recebe `@RequestBody Conteudo conteudo` e **devolve o mesmo objeto**
- `PUT` recebe `Conteudo` e usa `conteudo.getTitulo()`

No **seu** projeto a classe já existe — falta encaixar melhor no controller (veja o arquivo de comparação).

---

## Próximo

→ [03-ConteudoController.md](03-ConteudoController.md)
