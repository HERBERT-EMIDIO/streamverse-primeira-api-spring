# pom.xml e requisicoes.http

## pom.xml — a lista de compras

Arquivo: `streamverse/pom.xml`

### O que importa agora

1. **Java 17**  
   `<java.version>17</java.version>`

2. **Spring Boot parent**  
   Versão `4.2.0` — o “pai” que organiza versões das libs.

3. **Dependência web** (ligada):

```xml
<dependency>
  <groupId>org.springframework.boot</groupId>
  <artifactId>spring-boot-starter-webmvc</artifactId>
</dependency>
```

Isso traz o suporte à API HTTP.

4. **JPA e PostgreSQL** (comentados no seu projeto)  
   Correto para o Dia 1. Sem banco configurado, deixar isso ativo derruba a subida do app.

---

## requisicoes.http — seu painel de testes

Arquivo: `streamverse/requisicoes.http`

Hoje você tem (resumido):

```http
GET http://localhost:8080/conteudos

### Buscar conteudo por id
GET http://localhost:8080/conteudos/1

### Cadastrar conteudo
POST http://localhost:8080/conteudos
```

### Regras da extensão REST Client

1. Cada chamada precisa de `###` na linha de cima (ou o Send Request some)
2. A API precisa estar **rodando**
3. No POST/PUT com JSON, inclua:

```http
Content-Type: application/json

{
  "id": 1,
  "titulo": "Vingadores"
}
```

### Versão completa do curso (5 chamadas)

Veja em: [04-praticar/02-requisicoes-completas.http](../04-praticar/02-requisicoes-completas.http)

Você pode **copiar** para o seu `requisicoes.http` quando quiser — isso não muda o código Java.

---

## application.properties

Hoje só tem:

```properties
spring.application.name=streamverse
```

Mais tarde entram URL do banco, usuário, senha, etc.

---

## Próximo

→ [04-praticar](../04-praticar/)
