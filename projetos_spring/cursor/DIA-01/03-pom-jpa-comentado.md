# Etapa 2 — Comentar JPA e PostgreSQL

## Problema

Se o Initializr veio com **JPA + PostgreSQL** e você não configurou banco, a API **não sobe**.

## Solução do Dia 1

No `pom.xml`, **comentar** as dependências de banco (JPA e PostgreSQL).  
Deixar só o **webmvc** ativo.

## Por quê?

No Dia 1 o foco é endpoint. Banco volta no **Dia 2**.
