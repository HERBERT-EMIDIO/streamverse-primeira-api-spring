# Etapa 3 — Configuração (.env + properties)

## Três arquivos

| Arquivo | Onde | Função |
|---------|------|--------|
| `.env` | raiz do `streamverse` (ao lado do `pom.xml`) | senha e URL do banco |
| `.gitignore` | mesma pasta | impede subir `.env` |
| `application.properties` | `src/main/resources/` | liga o Spring ao `.env` |

## Ideia do `application.properties` (Dia 2)

```properties
spring.application.name=streamverse

spring.config.import=optional:file:.env[.properties]

spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USER}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
```

`ddl-auto=update` → o Hibernate cria/atualiza tabelas conforme as classes `@Entity`.

## `.env` (exemplo de forma — use SEUS valores)

```properties
DB_URL=jdbc:postgresql://...
DB_USER=...
DB_PASSWORD=...
```

Copie o modelo do material oficial e troque pelos dados do **seu** Supabase.

## Próximo

→ [05-camadas.md](05-camadas.md)
