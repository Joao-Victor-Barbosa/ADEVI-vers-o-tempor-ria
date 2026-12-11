package com.adevi.dto;

import java.util.List;

public final class CursoDtos {

    private CursoDtos() {
    }

    public record Salvar(
            String titulo,
            String instituicao,
            String descricao,
            String habilidadesEnsinadas,
            String linkAfiliado,
            Integer cargaHoraria,
            Long criadorId
    ) {
    }

    public record Resposta(
            Long id,
            String titulo,
            String instituicao,
            String descricao,
            String habilidadesEnsinadas,
            String linkAfiliado,
            Integer cargaHoraria,
            String origem,
            Long criadorId,
            String criadorNome,
            boolean recomendado,
            List<String> habilidadesCobertas
    ) {
    }
}
