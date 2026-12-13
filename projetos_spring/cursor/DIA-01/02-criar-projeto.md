# Etapa 1 — Criar o projeto

## Ferramenta

Spring Initializr (VS Code ou https://start.spring.io)

## Valores típicos da live

| Campo | Valor |
|-------|--------|
| Language | Java |
| Java | 17 |
| Group | `br.com.academiadosdevs` |
| Artifact | `streamverse` |
| Dependência | Spring Web (webmvc) |

## Depois de criar

```powershell
cd streamverse
.\mvnw spring-boot:run
```

Se subir: ok. Se quebrar por banco → próxima etapa.
