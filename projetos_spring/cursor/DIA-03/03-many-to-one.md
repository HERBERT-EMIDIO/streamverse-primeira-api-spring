# Ligar Video ao Conteudo (`@ManyToOne`)

## Ideia

Cada vídeo pertence a **um** conteúdo (filme/série).  
No banco: coluna `conteudo_id` na tabela `video`.

## No Java

`@ManyToOne` no `Video` aponta para `Conteudo`.

Isso é feito **na mão** na live (linhas marcadas com `// NOVO` no material).
