# Como rodar e testar (passo a passo)

## 1) Abrir o terminal na pasta do projeto

```powershell
cd C:\herbert\Cursos\CURSOS\CursosJava\Api_Spring_youtube\projetos_spring\streamverse
```

## 2) Subir a API

```powershell
.\mvnw spring-boot:run
```

Espere aparecer algo como “Started StreamverseApplication”.

Se der erro de porta ocupada, outra coisa já está usando o `8080`. Feche o processo antigo ou mude a porta depois.

## 3) Testar

### Opção A — REST Client (arquivo `.http`)

1. Abra `requisicoes.http`
2. Clique em **Send Request** acima da chamada
3. Veja a resposta no painel ao lado

### Opção B — navegador (só GET)

Cole no Chrome/Edge:

`http://localhost:8080/conteudos`

### Opção C — Thunder Client / Postman

Importe a collection do material da Academia dos Devs (página da entrega).

## 4) Parar a API

No terminal onde ela está rodando: `Ctrl + C`.

---

## Checklist “está funcionando?”

- [ ] `mvnw spring-boot:run` sobe sem erro
- [ ] GET `/conteudos` devolve texto
- [ ] GET `/conteudos/1` devolve texto com o id
- [ ] POST `/conteudos` devolve algo (mesmo que texto fixo)

---

## Problema comum da live

**App não sobe por causa do JPA/PostgreSQL.**

Solução do curso: comentar no `pom.xml` as dependências de JPA e PostgreSQL (você já fez isso). Bom sinal.
