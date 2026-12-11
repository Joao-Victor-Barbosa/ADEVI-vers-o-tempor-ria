package com.adevi.controller;

import com.adevi.dto.CursoDtos;
import com.adevi.service.CursoService;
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
@RequestMapping("/api/cursos")
@CrossOrigin(origins = "http://localhost:5173")
public class CursoController {

    private final CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CursoDtos.Resposta criar(@RequestBody CursoDtos.Salvar requisicao) {
        return cursoService.criar(requisicao);
    }

    @GetMapping
    public List<CursoDtos.Resposta> listar(
            @RequestParam(required = false) Long usuarioId,
            @RequestParam(required = false) String busca
    ) {
        return cursoService.listar(usuarioId, busca);
    }

    @GetMapping("/{id}")
    public CursoDtos.Resposta buscar(
            @PathVariable Long id,
            @RequestParam(required = false) Long usuarioId
    ) {
        return cursoService.buscar(id, usuarioId);
    }

    @PutMapping("/{id}")
    public CursoDtos.Resposta atualizar(@PathVariable Long id, @RequestBody CursoDtos.Salvar requisicao) {
        return cursoService.atualizar(id, requisicao);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        cursoService.excluir(id);
    }
}
