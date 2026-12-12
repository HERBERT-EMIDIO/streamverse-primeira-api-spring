# API, REST e HTTP — sem enrolação

## O que é uma API?

**API** = um contrato: “se você pedir assim, eu respondo assado”.

No seu caso: o computador manda um pedido HTTP para `localhost:8080`, e o Spring responde texto ou JSON.

---

## O que é HTTP?

É o “idioma” da web. Toda conversa tem:

1. **URL** — o endereço (`http://localhost:8080/conteudos`)
2. **Método (verbo)** — o que você quer fazer
3. **Corpo (body)** — dados extras (comum no POST/PUT), em JSON
4. **Resposta** — o que o servidor devolve

---

## Os 4 verbos que você usa no Dia 1

| Verbo | Significado simples | Exemplo no StreamVerse |
|-------|---------------------|------------------------|
| **GET** | Quero **ler** | Listar ou buscar conteúdo |
| **POST** | Quero **criar** | Cadastrar um filme novo |
| **PUT** | Quero **substituir/atualizar** | Mudar o título |
| **DELETE** | Quero **apagar** | Excluir pelo id |

Dica de memória: **CRUD**

- **C**reate → POST  
- **R**ead → GET  
- **U**pdate → PUT  
- **D**elete → DELETE  

---

## O que é REST?

É um **estilo** de API HTTP. Em REST, os recursos têm URL clara:

- `/conteudos` → coleção
- `/conteudos/5` → um item específico (id = 5)

E o verbo diz a ação. Simples assim, no nível do Dia 1.

---

## O que é JSON?

JSON = texto organizado em **chave: valor**.

```json
{
  "id": 1,
  "titulo": "Vingadores"
}
```

O Spring consegue transformar isso na classe Java `Conteudo` (e o contrário).

---

## localhost:8080

- **localhost** = este computador  
- **8080** = porta padrão do Spring Boot  
- Sem a API rodando, o teste falha (conexão recusada)

---

## Próximo

→ [02-spring-boot-anotacoes.md](02-spring-boot-anotacoes.md)
