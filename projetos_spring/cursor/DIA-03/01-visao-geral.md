# Visão geral do Dia 03

No fim do evento você tem:

1. API com **conteúdos** e **vídeos**  
2. Relação vídeo → conteúdo (`@ManyToOne`)  
3. Dados de exemplo (catálogo)  
4. **Front** (site) consumindo a API  
5. Projeto no **GitHub** (sem senha)

## Novos endpoints (além dos do Dia 2)

| Método | Caminho | Função |
|--------|---------|--------|
| GET | `/conteudos/{id}/videos` | Vídeos de um conteúdo |
| POST | `/conteudos/{id}/videos` | Cadastrar vídeo |
| PUT | `/videos/{id}` | Atualizar vídeo |
| DELETE | `/videos/{id}` | Excluir vídeo |
| PUT | `/videos/{id}/progresso` | Progresso assistido |
| GET | `/conteudos?genero=...` | Filtrar por gênero |
