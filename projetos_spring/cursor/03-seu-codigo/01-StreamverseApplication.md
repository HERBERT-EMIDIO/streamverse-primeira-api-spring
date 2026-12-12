# Arquivo: StreamverseApplication.java

Caminho real:

`streamverse/src/main/java/br/com/academiadosdevs/streamverse/StreamverseApplication.java`

---

## O que este arquivo faz?

É o **interruptor**. Sem ele, a API não sobe.

Quando você roda `mvnw spring-boot:run` (ou o botão Run no IDE), o Java executa o método `main`.

---

## Código (ideia)

```java
@SpringBootApplication
public class StreamverseApplication {

    public static void main(String[] args) {
        SpringApplication.run(StreamverseApplication.class, args);
    }
}
```

### Linha a linha (simples)

1. `@SpringBootApplication`  
   Diz: “esta é a aplicação Spring Boot; procure controllers, configs, etc.”

2. `public static void main(...)`  
   Ponto de entrada do Java (igual qualquer app Java).

3. `SpringApplication.run(...)`  
   Sobe o servidor embutido (Tomcat) e fica escutando em `8080`.

---

## Seus comentários no código

Você anotou o caminho e o comando para rodar. Isso é ótimo.

Resumo:

```text
cd ...\streamverse
.\mvnw spring-boot:run
```

Depois: `http://localhost:8080/...`

---

## Próximo

→ [02-Conteudo.md](02-Conteudo.md)
