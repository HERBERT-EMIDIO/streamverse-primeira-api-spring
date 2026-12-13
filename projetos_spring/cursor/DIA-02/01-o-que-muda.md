# O que muda do Dia 1 para o Dia 2

## Antes (Dia 1)

```
Thunder → Controller → devolve texto/JSON na hora
(nada fica salvo)
```

## Agora (Dia 2)

```
Thunder → Controller → Service → Repository → Banco (Supabase)
(dados ficam gravados)
```

## Novidades

1. **Banco PostgreSQL** no Supabase  
2. **JPA** de volta no `pom.xml`  
3. Código separado em pastas (**camadas**)  
4. Respostas com **status HTTP** certos (201, 404, 204…)  

## Pastas novas no código

```
.../streamverse/
  model/          ← Conteudo, TipoConteudo
  repository/     ← fala com o banco
  service/        ← regras / lógica
  controller/     ← recebe HTTP
```

## Próximo

→ [02-supabase.md](02-supabase.md)
