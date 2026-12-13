# Os mesmos 5 endpoints — agora com banco

URLs **iguais** ao Dia 1. O que muda é o **por dentro**.

| Verbo | URL | Dia 2 |
|-------|-----|--------|
| GET | `/conteudos` | Lista do banco |
| GET | `/conteudos/{id}` | Busca no banco (404 se não existe) |
| POST | `/conteudos` | Grava e devolve o salvo (201) |
| PUT | `/conteudos/{id}` | Atualiza (404 se não existe) |
| DELETE | `/conteudos/{id}` | Apaga (204 se ok, 404 se não achou) |

O JSON do conteúdo fica mais completo (título, descrição, tipo, gênero, capas… — conforme a live).

## Próximo

→ [07-status-http.md](07-status-http.md)
