package br.com.academiadosdevs.streamverse.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.academiadosdevs.streamverse.model.Conteudo;
import br.com.academiadosdevs.streamverse.service.ConteudoService;

// Libera o site (Live Server) para chamar esta API.
@CrossOrigin
@RestController
public class ConteudoController {

    private final ConteudoService conteudoService;

    public ConteudoController(ConteudoService conteudoService) {
        this.conteudoService = conteudoService;
    }

    @GetMapping("/conteudos")
    public List<Conteudo> listar(@RequestParam(required = false) String genero) {
        return conteudoService.listar(genero);
    }

    @GetMapping("/conteudos/{id}")
    public Conteudo buscarPorId(@PathVariable Long id) {
        return conteudoService.buscarPorId(id);
    }

    @PostMapping("/conteudos")
    public Conteudo criar(@RequestBody Conteudo conteudo) {
        return conteudoService.criar(conteudo);
    }

    @PutMapping("/conteudos/{id}")
    public Conteudo atualizar(@PathVariable Long id, @RequestBody Conteudo conteudo) {
        return conteudoService.atualizar(id, conteudo);
    }

    @DeleteMapping("/conteudos/{id}")
    public void excluir(@PathVariable Long id) {
        conteudoService.excluir(id);
    }
}
