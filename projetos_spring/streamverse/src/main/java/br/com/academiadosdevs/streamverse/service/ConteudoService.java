package br.com.academiadosdevs.streamverse.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import br.com.academiadosdevs.streamverse.model.Conteudo;
import br.com.academiadosdevs.streamverse.repository.ConteudoRepository;

@Service
public class ConteudoService {

    private final ConteudoRepository conteudoRepository;

    public ConteudoService(ConteudoRepository conteudoRepository) {
        this.conteudoRepository = conteudoRepository;
    }

    public List<Conteudo> listar(String genero) {
        if (genero == null || genero.isBlank()) {
            return conteudoRepository.findAll();
        }
        return conteudoRepository.findByGenero(genero);
    }

    public Conteudo buscarPorId(Long id) {
        Conteudo conteudo = conteudoRepository.findById(id).orElse(null);
        if (conteudo == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Conteúdo não encontrado");
        }
        return conteudo;
    }

    public Conteudo criar(Conteudo conteudo) {
        return conteudoRepository.save(conteudo);
    }

    public Conteudo atualizar(Long id, Conteudo dados) {
        Conteudo conteudo = buscarPorId(id);
        conteudo.setTitulo(dados.getTitulo());
        conteudo.setDescricao(dados.getDescricao());
        conteudo.setTipo(dados.getTipo());
        conteudo.setGenero(dados.getGenero());
        conteudo.setUrlCapa(dados.getUrlCapa());
        conteudo.setUrlBanner(dados.getUrlBanner());
        return conteudoRepository.save(conteudo);
    }

    public void excluir(Long id) {
        Conteudo conteudo = buscarPorId(id);
        conteudoRepository.delete(conteudo);
    }
}
