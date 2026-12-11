package com.adevi.dto;

import com.adevi.model.StatusCarreira;

public final class UsuarioDtos {

    private UsuarioDtos() {
    }

    public record Criar(
            String nome,
            String email,
            String senha,
            String habilidades,
            StatusCarreira statusCarreira
    ) {
    }

    public record Atualizar(
            String nome,
            String email,
            String senha,
            String habilidades,
            StatusCarreira statusCarreira
    ) {
    }

    public record Login(String email, String senha) {
    }

    public record Resposta(
            Long id,
            String nome,
            String email,
            String habilidades,
            StatusCarreira statusCarreira,
            boolean master
    ) {
    }
}
