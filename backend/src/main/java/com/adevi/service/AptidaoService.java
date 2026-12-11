package com.adevi.service;

import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class AptidaoService {

    public Set<String> tokenizar(String texto) {
        if (texto == null || texto.isBlank()) {
            return Set.of();
        }
        return Arrays.stream(texto.split("[,;|/]"))
                .map(parte -> parte.trim().toLowerCase(Locale.ROOT))
                .filter(parte -> !parte.isEmpty())
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }

    public boolean combina(String habilidade, String requisito) {
        return habilidade.equals(requisito)
                || habilidade.contains(requisito)
                || requisito.contains(habilidade);
    }

    public int percentual(String habilidadesUsuario, String requisitosVaga) {
        Set<String> requisitos = tokenizar(requisitosVaga);
        if (requisitos.isEmpty()) {
            return 100;
        }
        Set<String> habilidades = tokenizar(habilidadesUsuario);
        long atendidos = requisitos.stream()
                .filter(requisito -> habilidades.stream().anyMatch(habilidade -> combina(habilidade, requisito)))
                .count();
        return (int) Math.round(atendidos * 100.0 / requisitos.size());
    }

    public Set<String> faltantes(String habilidadesUsuario, Iterable<String> requisitosDasVagas) {
        Set<String> habilidades = tokenizar(habilidadesUsuario);
        Set<String> faltam = new LinkedHashSet<>();
        for (String requisitos : requisitosDasVagas) {
            for (String requisito : tokenizar(requisitos)) {
                boolean possui = habilidades.stream().anyMatch(habilidade -> combina(habilidade, requisito));
                if (!possui) {
                    faltam.add(requisito);
                }
            }
        }
        return faltam;
    }

    public Set<String> cobertas(String habilidadesEnsinadas, Set<String> faltantes) {
        Set<String> cobre = new LinkedHashSet<>();
        for (String ensinada : tokenizar(habilidadesEnsinadas)) {
            for (String falta : faltantes) {
                if (combina(ensinada, falta)) {
                    cobre.add(falta);
                }
            }
        }
        return cobre;
    }
}
