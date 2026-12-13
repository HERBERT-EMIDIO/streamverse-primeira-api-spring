package br.com.academiadosdevs.streamverse.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import br.com.academiadosdevs.streamverse.model.Video;
import br.com.academiadosdevs.streamverse.service.VideoService;

// Libera o site (Live Server) para chamar esta API.
@CrossOrigin
@RestController
public class VideoController {

    private final VideoService videoService;

    public VideoController(VideoService videoService) {
        this.videoService = videoService;
    }

    @GetMapping("/conteudos/{id}/videos")
    public List<Video> listar(@PathVariable Long id) {
        return videoService.listar(id);
    }

    @PostMapping("/conteudos/{id}/videos")
    public Video criar(@PathVariable Long id, @RequestBody Video video) {
        return videoService.criar(id, video);
    }

    @PutMapping("/videos/{id}")
    public Video atualizar(@PathVariable Long id, @RequestBody Video video) {
        return videoService.atualizar(id, video);
    }

    @DeleteMapping("/videos/{id}")
    public void excluir(@PathVariable Long id) {
        videoService.excluir(id);
    }

    @PutMapping("/videos/{id}/progresso")
    public Video salvarProgresso(@PathVariable Long id, @RequestBody Video progresso) {
        return videoService.salvarProgresso(id, progresso.getSegundosAssistidos());
    }
}
