# Jornada em 3 dias (linha do tempo)

```mermaid
flowchart LR
  A[Dia 1<br/>API responde] --> B[Dia 2<br/>Grava no banco]
  B --> C[Dia 3<br/>Site + videos]
```

---

## Dia 1 — A porta

**Meta:** a API atende pedidos HTTP.

```
Você  --GET/POST-->  Controller  --texto/JSON-->  Você
```

- Sem banco  
- 5 endpoints de `/conteudos`  
- Thunder Client  

---

## Dia 2 — O estoque

**Meta:** o que você cadastra **fica salvo**.

```
Você --> Controller --> Service --> Repository --> Supabase
```

- PostgreSQL (Supabase)  
- Camadas  
- Status: 200, 201, 204, 404  

---

## Dia 3 — A loja

**Meta:** site bonito + episódios (vídeos).

```
Navegador (front)  --CORS-->  API  --banco-->  Conteudo + Video
```

- `@ManyToOne` (vídeo pertence a conteúdo)  
- `@CrossOrigin` (site pode chamar a API)  
- Filtro `?genero=`  
- Dados de exemplo + front  

---

## Em uma frase cada dia

| Dia | Uma frase |
|-----|-----------|
| 1 | “A API fala comigo.” |
| 2 | “A API guarda de verdade.” |
| 3 | “Tem site e tem episódios.” |
