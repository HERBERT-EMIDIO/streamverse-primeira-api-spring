# Como trabalhar neste projeto (fluxo do dia a dia)

## Estrutura no GitHub

```
projetos_spring/          ← raiz do repositório
├── streamverse/          ← código da API Spring
├── cursor/               ← seus estudos (professor / anotações)
└── README.md             ← apresentação do repo
```

## Fluxo recomendado (estudando)

### 1) Antes de codar

```powershell
cd C:\herbert\Cursos\CURSOS\CursosJava\Api_Spring_youtube\projetos_spring
git status
git pull
```

`pull` evita surpresa se você alterou algo em outro lugar.

### 2) Estude / altere o código

- Código da aula → pasta `streamverse/`  
- Anotações → pasta `cursor/`  

### 3) Teste a API

```powershell
cd streamverse
.\mvnw spring-boot:run
```

### 4) Quando algo funcionar (ou no fim do estudo)

```powershell
cd ..
git status
git add streamverse cursor README.md
git commit -m "Descreva o que você aprendeu ou corrigiu"
git push
```

### Regra de ouro

**Um commit = uma ideia clara.**  
Ex.: “Adiciona DELETE no controller” é melhor que misturar 10 assuntos.

---

## Nome do repositório

| Nome | Por quê |
|------|---------|
| `streamverse-primeira-api-spring` | Diz o projeto (StreamVerse) + o tema (primeira API Spring) |

Outros nomes bons (se quiser renomear depois):

- `streamverse-api-spring-boot`  
- `academia-devs-streamverse`  

---

## Dois remotes? (se ainda existir o antigo)

Você já tinha: `api-spring-youtube`.

Pode ficar assim:

```powershell
git remote -v
```

- `origin` → repositório novo com nome sugestivo  
- `youtube` → remoto antigo (opcional, histórico/aula do YouTube)  

Para enviar só ao novo:

```powershell
git push -u origin main
```

---

## Checklist rápido “subi certo?”

- [ ] `git status` limpo (ou só arquivos que você ainda não quer)  
- [ ] `oracleJdk` e `target` **não** aparecem no commit  
- [ ] Abriu o GitHub no navegador e viu os arquivos  
- [ ] README aparece na página inicial do repo  

---

## Próximo

→ [04-erros-comuns.md](04-erros-comuns.md)
