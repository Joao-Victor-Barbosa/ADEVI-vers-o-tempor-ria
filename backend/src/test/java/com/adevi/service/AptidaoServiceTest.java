package com.adevi.service;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AptidaoServiceTest {

    private final AptidaoService service = new AptidaoService();

    @Test
    void calculaPercentualPelosRequisitosDaVaga() {
        int percentual = service.percentual("Java, SQL", "Java, SQL, Spring");
        assertEquals(67, percentual);
    }

    @Test
    void aceitaHabilidadeQueContemORequisito() {
        int percentual = service.percentual("Excel avançado, Comunicação", "Excel, Comunicação");
        assertEquals(100, percentual);
    }

    @Test
    void apontaHabilidadeQueAVagaPedeEAPessoaNaoTem() {
        Set<String> faltantes = service.faltantes("Java, SQL", List.of("Java, SQL, Power BI"));
        assertTrue(faltantes.contains("power bi"));
        assertEquals(1, faltantes.size());
    }

    @Test
    void cursoCobreLacunaQuandoEnsinaAHabilidadeQueFalta() {
        Set<String> cobertas = service.cobertas("Power BI, Excel", Set.of("power bi", "liderança"));
        assertTrue(cobertas.contains("power bi"));
        assertEquals(1, cobertas.size());
    }
}
