# Erros comuns de Git (e o que fazer)

## “Your branch is ahead of origin/main”

Você tem commits locais que ainda **não** foram enviados.

```powershell
git push
```

---

## “failed to push… rejected”

Alguém (ou você em outro PC) enviou commits que você não tem.

```powershell
git pull
git push
```

Se o Git pedir merge, aceite e depois `git push`.

---

## Commit sem querer / mensagem errada (ainda NÃO deu push)

Só se for o **último** commit e você mesmo criou:

```powershell
git commit --amend -m "Mensagem nova"
```

Se já deu `push`, **não** use amend sem saber o que é force push.

---

## Arquivo grande / JDK foi para o Git?

Se `oracleJdk` aparecer no `git status`, **não** dê `git add` nele.  
Confira o `.gitignore`:

```text
oracleJdk-*/
target/
```

---

## “Permission denied” / login GitHub

```powershell
gh auth status
gh auth login
```

---

## Mudei demais e quero desfazer um arquivo (cuidado)

Descarta mudanças **não commitadas** daquele arquivo:

```powershell
git restore caminho/do/arquivo.java
```

Só use se tiver certeza — some as alterações locais daquele arquivo.

---

## Dúvida

Me pergunte: “Git: o que significa esta mensagem?” e cole o erro.  
Eu te digo o próximo comando **sem pular etapas perigosas**.
