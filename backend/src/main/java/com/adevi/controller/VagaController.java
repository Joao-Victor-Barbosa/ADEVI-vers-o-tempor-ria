package com.adevi.controller;

import com.adevi.dto.VagaDtos;
import com.adevi.service.VagaService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/vagas")
@CrossOrigin(origins = "http://localhost:5173")
public class VagaController {

    private final VagaService vagaService;

    public VagaController(VagaService vagaService) {
        this.vagaService = vagaService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VagaDtos.Resposta criar(@RequestBody VagaDtos.Salvar requisicao) {
        return vagaService.criar(requisicao);
    }

    @GetMapping
    public List<VagaDtos.Resposta> listar(
            @RequestParam(required = false) Long usuarioId,
            @RequestParam(required = false) String busca,
            @RequestParam(defaultValue = "false") boolean apenasEsg
    ) {
        return vagaService.listar(usuarioId, busca, apenasEsg);
    }

    @GetMapping("/{id}")
    public VagaDtos.Resposta buscar(
            @PathVariable Long id,
            @RequestParam(required = false) Long usuarioId
    ) {
        return vagaService.buscar(id, usuarioId);
    }

    @PutMapping("/{id}")
    public VagaDtos.Resposta atualizar(@PathVariable Long id, @RequestBody VagaDtos.Salvar requisicao) {
        return vagaService.atualizar(id, requisicao);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        vagaService.excluir(id);
    }
}
