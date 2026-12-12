package br.com.academiadosdevs.streamverse;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//rodar com o comando abaixo no terminal do projeto
// 1. Caminho: cd C:\herbert\Cursos\CursosJava\Api_Spring_youtube\projetos_spring\streamverse
// 2. Comando: mvnw spring-boot:run
//api =localhost + recurso(filmes) + verbo(pegar-deletar-criar-atualizar)
//@.. = anotation = classe principal definida para o spring
//

@SpringBootApplication
public class StreamverseApplication {

	public static void main(String[] args) {
		SpringApplication.run(StreamverseApplication.class, args);
	}

}
