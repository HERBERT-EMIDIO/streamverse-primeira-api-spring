# Dia 01 em 1 página

## Ideia

API = garçom digital.  
Você pede por HTTP → Spring responde.  
Recurso: **conteúdos** (filmes / séries / animes).

## Arquivos que importam

| Arquivo | Função |
|---------|--------|
| `StreamverseApplication` | Liga o servidor |
| `Conteudo` | Modelo: `id`, `titulo` |
| `ConteudoController` | As 5 portas da API |
| `pom.xml` | Web ligado; JPA comentado |
| `requisicoes.http` | Testes |

## Os 5 endpoints

| Verbo | URL | O que faz |
|-------|-----|-----------|
| GET | `/conteudos` | Listar |
| GET | `/conteudos/{id}` | Buscar um |
| POST | `/conteudos` | Cadastrar (JSON) |
| PUT | `/conteudos/8` | Atualizar (JSON + **número**) |
| DELETE | `/conteudos/1` | Excluir |

## Truques que você já aprendeu

1. POST/PUT precisam de `Content-Type: application/json`  
2. PUT/DELETE/GET-um: id é **número** (`/8`), nunca `/conteudo`  
3. `@PathVariable` = URL · `@RequestBody` = JSON do body  
4. Ainda **não** grava em banco (só responde) — banco vem depois  

## Erros que você já venceu

| Status | Causa |
|--------|--------|
| 415 | Faltou header JSON |
| 400 em `/conteudos/conteudo` | Id não era número |

## Pronto para o Dia 2 quando…

- [ ] Os 5 endpoints respondem 200 no Thunder  
- [ ] Você sabe dizer o que cada anotação faz  
- [ ] Entende: hoje é memória da requisição, não banco  

→ Agora pode abrir o material do **Dia 2**.
