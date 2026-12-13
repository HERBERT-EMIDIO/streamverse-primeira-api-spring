package br.com.academiadosdevs.streamverse.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import br.com.academiadosdevs.streamverse.model.Conteudo;
import br.com.academiadosdevs.streamverse.model.Video;
import br.com.academiadosdevs.streamverse.repository.VideoRepository;

@Service
public class VideoService {

    private final VideoRepository videoRepository;
    private final ConteudoService conteudoService;

    public VideoService(VideoRepository videoRepository, ConteudoService conteudoService) {
        this.videoRepository = videoRepository;
        this.conteudoService = conteudoService;
    }

    public List<Video> listar(Long conteudoId) {
        return videoRepository.findByConteudoIdOrderByTemporadaAscNumeroAsc(conteudoId);
    }

    public Video buscarPorId(Long id) {
        Video video = videoRepository.findById(id).orElse(null);
        if (video == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Vídeo não encontrado");
        }
        return video;
    }

    public Video criar(Long conteudoId, Video video) {
        Conteudo conteudo = conteudoService.buscarPorId(conteudoId);
        video.setConteudo(conteudo);
        return videoRepository.save(video);
    }

    public Video atualizar(Long id, Video dados) {
        Video video = buscarPorId(id);
        video.setTitulo(dados.getTitulo());
        video.setTemporada(dados.getTemporada());
        video.setNumero(dados.getNumero());
        video.setUrlYoutube(dados.getUrlYoutube());
        video.setFimAberturaSegundos(dados.getFimAberturaSegundos());
        return videoRepository.save(video);
    }

    public void excluir(Long id) {
        Video video = buscarPorId(id);
        videoRepository.delete(video);
    }

    public Video salvarProgresso(Long id, Integer segundosAssistidos) {
        Video video = buscarPorId(id);
        video.setSegundosAssistidos(segundosAssistidos);
        return videoRepository.save(video);
    }
}
