# Mapa das pastas (o que importa)

Você não precisa decorar tudo. Foque nestes pontos:

```
streamverse/
├── pom.xml                          ← lista de “ingredientes” (dependências Maven)
├── requisicoes.http                 ← testes HTTP dentro do VS Code / Cursor
├── src/main/java/.../streamverse/
│   ├── StreamverseApplication.java  ← botão “ligar” a aplicação
│   ├── Conteudo.java                ← modelo: o que é um conteúdo
│   └── ConteudoController.java      ← portas da API (endpoints)
├── src/main/resources/
│   └── application.properties       ← configs (nome do app, porta, etc.)
└── src/test/...                     ← testes automáticos (por enquanto quase vazio)
```

---

## Cada peça em 1 linha

| Arquivo | Função |
|---------|--------|
| `StreamverseApplication.java` | Liga o Spring Boot |
| `ConteudoController.java` | Recebe os pedidos HTTP e responde |
| `Conteudo.java` | Representa um filme/série (id, título) |
| `pom.xml` | Diz quais bibliotecas o projeto usa |
| `requisicoes.http` | Você clica “Send Request” e testa |
| `application.properties` | Configurações (hoje só o nome) |

---

## O que você pode ignorar (por enquanto)

- Pasta `target/` → lixo de compilação (gerado automaticamente)
- Pasta `oracleJdk-27/` → JDK local (ferramenta, não é o código da aula)
- `.mvn/`, `mvnw`, `mvnw.cmd` → Maven Wrapper (roda o Maven sem instalar)
- `.github/` → automação / modernize (não é o foco do curso agora)

---

## Próximo passo

Vá para [02-conceitos](../02-conceitos/) e aprenda as ideias por trás do código.
