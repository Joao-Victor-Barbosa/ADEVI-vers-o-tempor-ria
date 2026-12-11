package com.adevi.service;

import com.adevi.dto.CursoDtos;
import com.adevi.model.Curso;
import com.adevi.model.Usuario;
import com.adevi.model.Vaga;
import com.adevi.repository.CursoRepository;
import com.adevi.repository.VagaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

@Service
@Transactional
public class CursoService {

    private final CursoRepository cursoRepository;
    private final VagaRepository vagaRepository;
    private final UsuarioService usuarioService;
    private final AptidaoService aptidaoService;

    public CursoService(
            CursoRepository cursoRepository,
            VagaRepository vagaRepository,
            UsuarioService usuarioService,
            AptidaoService aptidaoService
    ) {
        this.cursoRepository = cursoRepository;
        this.vagaRepository = vagaRepository;
        this.usuarioService = usuarioService;
        this.aptidaoService = aptidaoService;
    }

    public CursoDtos.Resposta criar(CursoDtos.Salvar requisicao) {
        Curso curso = new Curso();
        curso.setOrigem("manual");
        aplicar(curso, requisicao, true);
        Curso salvo = cursoRepository.save(curso);
        return paraResposta(salvo, faltantesDe(requisicao.criadorId()));
    }

    @Transactional(readOnly = true)
    public List<CursoDtos.Resposta> listar(Long usuarioId, String busca) {
        Set<String> faltantes = faltantesDe(usuarioId);
        String termo = busca == null ? "" : busca.trim().toLowerCase(Locale.ROOT);
        List<CursoDtos.Resposta> resposta = new ArrayList<>();
        for (Curso curso : cursoRepository.findAll()) {
            if (!termo.isEmpty() && !textoBusca(curso).contains(termo)) {
                continue;
            }
            resposta.add(paraResposta(curso, faltantes));
        }
        resposta.sort(Comparator
                .comparing(CursoDtos.Resposta::recomendado).reversed()
                .thenComparing(CursoDtos.Resposta::titulo, String.CASE_INSENSITIVE_ORDER));
        return resposta;
    }

    @Transactional(readOnly = true)
    public CursoDtos.Resposta buscar(Long id, Long usuarioId) {
        return paraResposta(carregar(id), faltantesDe(usuarioId));
    }

    public CursoDtos.Resposta atualizar(Long id, CursoDtos.Salvar requisicao) {
        Curso curso = carregar(id);
        aplicar(curso, requisicao, false);
        Curso salvo = cursoRepository.save(curso);
        Long referencia = requisicao.criadorId() != null ? requisicao.criadorId() : salvo.getCriador().getId();
        return paraResposta(salvo, faltantesDe(referencia));
    }

    public void excluir(Long id) {
        cursoRepository.delete(carregar(id));
    }

    private void aplicar(Curso curso, CursoDtos.Salvar requisicao, boolean criacao) {
        curso.setTitulo(obrigatorio(requisicao.titulo(), "Informe o título do curso."));
        curso.setInstituicao(obrigatorio(requisicao.instituicao(), "Informe a instituição."));
        curso.setDescricao(requisicao.descricao() == null ? "" : requisicao.descricao().trim());
        curso.setHabilidadesEnsinadas(requisicao.habilidadesEnsinadas() == null ? "" : requisicao.habilidadesEnsinadas().trim());
        String link = limparLink(requisicao.linkAfiliado());
        if (link != null) {
            cursoRepository.findByLinkAfiliado(link)
                    .filter(existente -> curso.getId() == null || !existente.getId().equals(curso.getId()))
                    .ifPresent(existente -> {
                        throw new ResponseStatusException(HttpStatus.CONFLICT, "Já existe um curso com este link. Nada foi duplicado.");
                    });
        }
        curso.setLinkAfiliado(link);
        if (requisicao.cargaHoraria() != null && requisicao.cargaHoraria() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A carga horária não pode ser negativa.");
        }
        curso.setCargaHoraria(requisicao.cargaHoraria());
        if (curso.getOrigem() == null || curso.getOrigem().isBlank()) {
            curso.setOrigem("manual");
        }
        if (criacao || requisicao.criadorId() != null) {
            if (requisicao.criadorId() == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O curso precisa de um usuário criador.");
            }
            Usuario criador = usuarioService.carregar(requisicao.criadorId());
            curso.setCriador(criador);
        }
    }

    private Set<String> faltantesDe(Long usuarioId) {
        if (usuarioId == null) {
            return Set.of();
        }
        String habilidades = usuarioService.carregar(usuarioId).getHabilidades();
        List<String> requisitos = vagaRepository.findAll().stream().map(Vaga::getRequisitos).toList();
        return aptidaoService.faltantes(habilidades, requisitos);
    }

    private CursoDtos.Resposta paraResposta(Curso curso, Set<String> faltantes) {
        Set<String> cobertas = faltantes.isEmpty()
                ? Set.of()
                : aptidaoService.cobertas(curso.getHabilidadesEnsinadas(), faltantes);
        return new CursoDtos.Resposta(
                curso.getId(),
                curso.getTitulo(),
                curso.getInstituicao(),
                curso.getDescricao(),
                curso.getHabilidadesEnsinadas(),
                curso.getLinkAfiliado(),
                curso.getCargaHoraria(),
                curso.getOrigem(),
                curso.getCriador().getId(),
                curso.getCriador().getNome(),
                !cobertas.isEmpty(),
                List.copyOf(cobertas)
        );
    }

    private Curso carregar(Long id) {
        return cursoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso não encontrado."));
    }

    private String textoBusca(Curso curso) {
        return (valor(curso.getTitulo()) + " "
                + valor(curso.getInstituicao()) + " "
                + valor(curso.getDescricao()) + " "
                + valor(curso.getHabilidadesEnsinadas())).toLowerCase(Locale.ROOT);
    }

    private String valor(String texto) {
        return texto == null ? "" : texto;
    }

    private String obrigatorio(String texto, String mensagem) {
        if (texto == null || texto.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, mensagem);
        }
        return texto.trim();
    }

    private String limparLink(String link) {
        if (link == null || link.isBlank()) {
            return null;
        }
        return link.trim();
    }
}
