package com.adevi.controller;

import com.adevi.dto.UsuarioDtos;
import com.adevi.service.UsuarioService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "http://localhost:5173")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public UsuarioDtos.Resposta criar(@RequestBody UsuarioDtos.Criar requisicao) {
        return usuarioService.criar(requisicao);
    }

    @PostMapping("/login")
    public UsuarioDtos.Resposta login(@RequestBody UsuarioDtos.Login requisicao) {
        return usuarioService.login(requisicao);
    }

    @GetMapping
    public List<UsuarioDtos.Resposta> listar(@RequestParam(required = false) Long solicitanteId) {
        return usuarioService.listar(solicitanteId);
    }

    @GetMapping("/{id}")
    public UsuarioDtos.Resposta buscar(@PathVariable Long id) {
        return usuarioService.buscar(id);
    }

    @PutMapping("/{id}")
    public UsuarioDtos.Resposta atualizar(@PathVariable Long id, @RequestBody UsuarioDtos.Atualizar requisicao) {
        return usuarioService.atualizar(id, requisicao);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        usuarioService.excluir(id);
    }
}
