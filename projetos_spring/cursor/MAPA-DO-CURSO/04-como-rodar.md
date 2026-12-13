# Como rodar tudo (API + site)

## 1) Ligar a API

```powershell
cd C:\herbert\Cursos\CURSOS\CursosJava\Api_Spring_youtube\projetos_spring\streamverse
.\mvnw spring-boot:run
```

Espere: `Started StreamverseApplication`  
API: `http://localhost:8080`

### Dados de exemplo

`DadosDeExemplo` só roda se o banco estiver **vazio**.  
Se já tem linhas do Dia 2, o catálogo grande **não** carrega.

Para carregar o catálogo da live:
1. No Supabase, limpe as tabelas `video` e `conteudo` (ou apague as linhas)
2. Suba a API de novo

---

## 2) Ligar o front

1. Extensão **Live Server** no VS Code / Cursor  
2. Abra a pasta `streamverse-frontend`  
3. Clique com botão direito em `index.html` → **Open with Live Server**  

Site: em geral `http://127.0.0.1:5500`

A API precisa estar rodando ao mesmo tempo.

---

## 3) Testar só a API

Abra `streamverse/requisicoes.http` e use **Send Request**.

Ou Thunder Client → `GET http://localhost:8080/conteudos`
