# Respostas dos exercícios (nível 3)

1. **Por que não lista filmes de verdade?**  
   Porque o método só retorna uma `String` fixa. Não há lista, nem banco, nem retorno de coleção de `Conteudo`.

2. **POST “salva” para duas pessoas?**  
   Não. No Dia 1 o POST só ecoa o JSON daquela requisição. Quando a requisição termina, o objeto some da memória daquele pedido. Não há armazenamento compartilhado ainda.

3. **`@PathVariable` vs `@RequestBody`**  
   - PathVariable: vem da **URL** (`/conteudos/10` → id = 10)  
   - RequestBody: vem do **corpo** (JSON do POST/PUT)
