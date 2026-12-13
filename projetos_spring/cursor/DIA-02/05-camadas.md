# Etapa 4 — As 4 camadas (quem faz o quê)

```
HTTP  →  Controller  →  Service  →  Repository  →  Banco
              ↑            ↑            ↑
           recebe       regras       SQL/JPA
```

| Pasta | Classe tipica | Papel |
|-------|---------------|--------|
| `model` | `Conteudo`, `TipoConteudo` | Como o dado é (campos + `@Entity`) |
| `repository` | `ConteudoRepository` | Salvar / buscar / apagar |
| `service` | `ConteudoService` | Lógica (ex.: “não achou → null”) |
| `controller` | `ConteudoController` | HTTP + status (200, 404…) |

## Analogia

- **Controller** = atendimento  
- **Service** = cozinha / decisão  
- **Repository** = estoque / geladeira (banco)  
- **Model** = a ficha do produto  

## Injeção

O controller recebe o service no construtor:

```java
public ConteudoController(ConteudoService conteudoService) {
    this.conteudoService = conteudoService;
}
```

O Spring “injeta” sozinho.

## Próximo

→ [06-endpoints-com-banco.md](06-endpoints-com-banco.md)
