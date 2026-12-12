package br.com.academiadosdevs.streamverse;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RequestMapping("/conteudos")
@RestController
public class ConteudoController {

	// endpoint = localhost:8080/conteudos
	// verbo = GET - pegar - ola, bem vindo ao streamverse

	// 1. Buscar conteudo (filmes e series ou animes) - GET
	// 2. Cadastrar conteudo (filmes e series ou animes) - POST
	// 3. Atualizar/Alterar conteudo (filmes e series ou animes) - PUT
	// 4. Deletar conteudo (filmes e series ou animes) - DELETE

	// 1. Pegar e listar todos os conteudos (filmes e series ou animes) - GET
	@GetMapping
	public String listar() {
		return "Listando so Conteudos aqui...";
	}

	// 2. Pegar e listar um conteudo especifico (filmes e series ou animes) - GET
	@GetMapping("/{id}")
	public String buscarPorId(@PathVariable Long id) {
		
		if(id <= 100) {
			return "Listando um conteudo especifico aqui...(< 100)" + id;
		} else {
			return "Listando um conteudo especifico aqui...(>100)" + id;
		}
	}

	// 3. Cadastrar conteudo - POST
	// JSON no corpo da requisição (chave: valor) vira objeto Conteudo
	@PostMapping
	public Conteudo cadastrar(@RequestBody Conteudo conteudo) {
		return conteudo;
	}

	// 4. Alterar conteudo especifico - PUT
	// URL precisa de NÚMERO: /conteudos/1  (não /conteudos/conteudo)
	@PutMapping("/{id}")
	public String atualizar(@PathVariable Long id, @RequestBody Conteudo conteudo) {
		String titulo = conteudo.getTitulo();
		return "Alterando o conteúdo id=" + id + " para o titulo: " + titulo;
	}

	// 5. Deletar conteudo especifico - DELETE
	@DeleteMapping("/{id}")
	public String excluir(@PathVariable Long id) {
		return "Excluindo conteúdo id = " + id;
	}

}
