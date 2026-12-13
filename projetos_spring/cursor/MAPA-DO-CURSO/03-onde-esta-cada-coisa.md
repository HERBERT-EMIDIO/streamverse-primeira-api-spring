# Onde está cada coisa no projeto

```
projetos_spring/
│
├── streamverse/                 ← API (cérebro)
│   ├── .env                     ← senha do banco (NÃO sobe no Git)
│   ├── requisicoes.http         ← testes
│   └── src/main/java/.../
│       ├── model/               ← Conteudo, Video, TipoConteudo
│       ├── repository/          ← fala com o banco
│       ├── service/             ← regras
│       ├── controller/          ← HTTP + @CrossOrigin
│       └── DadosDeExemplo.java  ← catálogo automático (se banco vazio)
│
├── streamverse-frontend/        ← SITE (vitrine)
│   ├── index.html               ← catálogo
│   ├── assistir.html            ← player
│   ├── admin.html               ← painel
│   ├── js/api.js                ← chama localhost:8080
│   └── imagens/                 ← capas
│
└── cursor/                      ← seus estudos
    ├── DIA-01 / DIA-02 / DIA-03
    └── MAPA-DO-CURSO/           ← este mapa
```

## Relação Conteudo × Video

```mermaid
flowchart LR
  C[Conteudo<br/>filme/serie] -->|tem varios| V[Video<br/>episodio]
  V -->|ManyToOne| C
```
