# Comandos essenciais (cole na parede)

Abra o terminal na pasta do projeto:

```powershell
cd C:\herbert\Cursos\CURSOS\CursosJava\Api_Spring_youtube\projetos_spring
```

---

## Ver o que está acontecendo

```powershell
git status
```

Mostra: arquivos novos, alterados, prontos para commit.

```powershell
git log --oneline -10
```

Últimos 10 commits (histórico curto).

```powershell
git diff
```

O que mudou linha a linha (ainda não commitado).

---

## Salvar uma “foto” (commit)

```powershell
git add .
```

Prepara **tudo** que mudou (respeitando `.gitignore`).

Ou só um arquivo:

```powershell
git add streamverse/src/main/java/br/com/academiadosdevs/streamverse/ConteudoController.java
```

Depois:

```powershell
git commit -m "Mensagem clara do que mudou"
```

Exemplos bons de mensagem:

- `Corrige POST e PUT do ConteudoController`
- `Adiciona caderno de estudos na pasta cursor`
- `Completa os 5 endpoints do Dia 1`

Evite: `update`, `asdf`, `teste`.

---

## Enviar / trazer do GitHub

```powershell
git push
```

Sobe seus commits para o remoto (`origin`).

```powershell
git pull
```

Baixa commits que estão no GitHub e você ainda não tem.

---

## Clonar (primeira vez em outro PC)

```powershell
git clone https://github.com/HERBERT-EMIDIO/streamverse-primeira-api-spring.git
cd streamverse-primeira-api-spring
```

---

## Remotos (onde está o GitHub)

```powershell
git remote -v
```

Mostra a URL do repositório.

---

## Branch (resumo bem curto)

No começo, use só `main`.

```powershell
git branch
```

Mais tarde: criar branch para experimentar sem quebrar a main.

---

## O que NÃO versionar

Já está no `.gitignore` do `streamverse`:

- `target/` (compilado)  
- `oracleJdk-*/` (JDK local, pesado)  
- `.idea/`, `.vscode/` (config do editor)  

Nunca suba senha, `.env` com secret, token.

---

## Próximo

→ [03-como-trabalhar-neste-projeto.md](03-como-trabalhar-neste-projeto.md)
