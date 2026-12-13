# Testar o Dia 2

## Antes

1. `.env` preenchido com **seu** Supabase  
2. `.\mvnw spring-boot:run` sobe sem erro  
3. Collection do Dia 2 importada no Thunder (site da Academia)

## Roteiro rápido

1. **POST** cadastrar → espere **201**  
2. **GET** listar → deve aparecer o item  
3. **GET** id inexistente → **404**  
4. **PUT** id existente → **200**  
5. **DELETE** → **204**  

## Se não sobe

- Senha/URL do `.env` errada?  
- JPA/PostgreSQL no `pom`?  
- Internet ok para alcançar o Supabase?

## Próximo

→ [09-checklist.md](09-checklist.md)
