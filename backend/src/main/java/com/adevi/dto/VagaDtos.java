package com.adevi.dto;

import java.time.LocalDate;

public final class VagaDtos {

    private VagaDtos() {
    }

    public record Salvar(
            String titulo,
            String empresa,
            String descricao,
            String requisitos,
            String localidade,
            String linkCandidatura,
            LocalDate dataAbertura,
            LocalDate dataEncerramento,
            Boolean seloEsgVerificado,
            String tipoCertificacao,
            String linkComprovante,
            Boolean ativa,
            Long criadorId
    ) {
    }

    public record Resposta(
            Long id,
            String titulo,
            String empresa,
            String descricao,
            String requisitos,
            String localidade,
            String linkCandidatura,
            LocalDate dataAbertura,
            LocalDate dataEncerramento,
            boolean seloEsgVerificado,
            String tipoCertificacao,
            String linkComprovante,
            boolean ativa,
            Long criadorId,
            String criadorNome,
            Integer percentualAptidao,
            boolean encerraLogo,
            boolean abriuAgora
    ) {
    }
}
