# Testar — Thunder / REST Client

## Regras de ouro

1. API rodando  
2. POST/PUT: header `Content-Type: application/json`  
3. Body em modo **JSON**  
4. PUT/DELETE/GET-um: id **numérico** (`/8`), nunca `/conteudo`

## Erros que você já venceu

| Status | Causa |
|--------|--------|
| 415 | Faltou Content-Type JSON |
| 400 em `/conteudos/conteudo` | Id não era número |
