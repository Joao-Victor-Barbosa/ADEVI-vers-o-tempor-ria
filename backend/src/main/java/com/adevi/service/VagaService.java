package com.adevi.service;

import com.adevi.dto.VagaDtos;
import com.adevi.model.Usuario;
import com.adevi.model.Vaga;
import com.adevi.repository.VagaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

@Service
@Transactional
public class VagaService {

    private static final Set<String> CERTIFICACOES = Set.of("ABNT PR 2030", "Sistema B");

    private final VagaRepository vagaRepository;
    private final UsuarioService usuarioService;
    private final AptidaoService aptidaoService;

    public VagaService(VagaRepository vagaRepository, UsuarioService usuarioService, AptidaoService aptidaoService) {
        this.vagaRepository = vagaRepository;
        this.usuarioService = usuarioService;
        this.aptidaoService = aptidaoService;
    }

    public VagaDtos.Resposta criar(VagaDtos.Salvar requisicao) {
        Vaga vaga = new Vaga();
        aplicar(vaga, requisicao, true);
        return paraResposta(vagaRepository.save(vaga), habilidadesDe(requisicao.criadorId()), LocalDate.now());
    }

    @Transactional(readOnly = true)
    public List<VagaDtos.Resposta> listar(Long usuarioId, String busca, boolean apenasEsg) {
        String habilidades = usuarioId == null ? null : usuarioService.carregar(usuarioId).getHabilidades();
        String termo = busca == null ? "" : busca.trim().toLowerCase(Locale.ROOT);
        LocalDate hoje = LocalDate.now();
        List<VagaDtos.Resposta> resposta = new ArrayList<>();
        for (Vaga vaga : vagaRepository.findAll()) {
            if (apenasEsg && !vaga.isSeloEsgVerificado()) {
                continue;
            }
            if (!termo.isEmpty() && !textoBusca(vaga).contains(termo)) {
                continue;
            }
            resposta.add(paraResposta(vaga, habilidades, hoje));
        }
        resposta.sort((primeira, segunda) -> {
            int aptidaoPrimeira = primeira.percentualAptidao() == null ? -1 : primeira.percentualAptidao();
            int aptidaoSegunda = segunda.percentualAptidao() == null ? -1 : segunda.percentualAptidao();
            if (aptidaoPrimeira != aptidaoSegunda) {
                return Integer.compare(aptidaoSegunda, aptidaoPrimeira);
            }
            LocalDate aberturaPrimeira = primeira.dataAbertura() == null ? LocalDate.MIN : primeira.dataAbertura();
            LocalDate aberturaSegunda = segunda.dataAbertura() == null ? LocalDate.MIN : segunda.dataAbertura();
            return aberturaSegunda.compareTo(aberturaPrimeira);
        });
        return resposta;
    }

    @Transactional(readOnly = true)
    public VagaDtos.Resposta buscar(Long id, Long usuarioId) {
        String habilidades = usuarioId == null ? null : usuarioService.carregar(usuarioId).getHabilidades();
        return paraResposta(carregar(id), habilidades, LocalDate.now());
    }

    public VagaDtos.Resposta atualizar(Long id, VagaDtos.Salvar requisicao) {
        Vaga vaga = carregar(id);
        aplicar(vaga, requisicao, false);
        Long referencia = requisicao.criadorId() != null ? requisicao.criadorId() : vaga.getCriador().getId();
        return paraResposta(vagaRepository.save(vaga), habilidadesDe(referencia), LocalDate.now());
    }

    public void excluir(Long id) {
        vagaRepository.delete(carregar(id));
    }

    private void aplicar(Vaga vaga, VagaDtos.Salvar requisicao, boolean criacao) {
        vaga.setTitulo(obrigatorio(requisicao.titulo(), "Informe o título da vaga."));
        vaga.setEmpresa(obrigatorio(requisicao.empresa(), "Informe a empresa."));
        vaga.setDescricao(requisicao.descricao() == null ? "" : requisicao.descricao().trim());
        vaga.setRequisitos(requisicao.requisitos() == null ? "" : requisicao.requisitos().trim());
        vaga.setLocalidade(requisicao.localidade() == null ? "" : requisicao.localidade().trim());
        vaga.setLinkCandidatura(limparLink(requisicao.linkCandidatura()));
        if (requisicao.dataAbertura() != null && requisicao.dataEncerramento() != null
                && requisicao.dataEncerramento().isBefore(requisicao.dataAbertura())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A data de encerramento não pode ser anterior à abertura.");
        }
        vaga.setDataAbertura(requisicao.dataAbertura());
        vaga.setDataEncerramento(requisicao.dataEncerramento());
        boolean selo = Boolean.TRUE.equals(requisicao.seloEsgVerificado());
        vaga.setSeloEsgVerificado(selo);
        if (selo) {
            String certificacao = requisicao.tipoCertificacao() == null ? "" : requisicao.tipoCertificacao().trim();
            if (!CERTIFICACOES.contains(certificacao)) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O Selo ESG exige certificação ABNT PR 2030 ou Sistema B.");
            }
            String comprovante = limparLink(requisicao.linkComprovante());
            if (comprovante == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Informe o link do comprovante do Selo ESG Verificado.");
            }
            vaga.setTipoCertificacao(certificacao);
            vaga.setLinkComprovante(comprovante);
        } else {
            vaga.setTipoCertificacao(null);
            vaga.setLinkComprovante(null);
        }
        if (requisicao.ativa() != null) {
            vaga.setAtiva(requisicao.ativa());
        } else if (criacao) {
            vaga.setAtiva(true);
        }
        if (criacao || requisicao.criadorId() != null) {
            if (requisicao.criadorId() == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A vaga precisa de um usuário criador.");
            }
            Usuario criador = usuarioService.carregar(requisicao.criadorId());
            vaga.setCriador(criador);
        }
    }

    private Vaga carregar(Long id) {
        return vagaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Vaga não encontrada."));
    }

    private String habilidadesDe(Long usuarioId) {
        if (usuarioId == null) {
            return null;
        }
        return usuarioService.carregar(usuarioId).getHabilidades();
    }

    private VagaDtos.Resposta paraResposta(Vaga vaga, String habilidades, LocalDate hoje) {
        Integer percentual = habilidades == null ? null : aptidaoService.percentual(habilidades, vaga.getRequisitos());
        boolean encerraLogo = vaga.getDataEncerramento() != null
                && !vaga.getDataEncerramento().isBefore(hoje)
                && !vaga.getDataEncerramento().isAfter(hoje.plusDays(7));
        boolean abriuAgora = vaga.getDataAbertura() != null
                && !vaga.getDataAbertura().isAfter(hoje)
                && !vaga.getDataAbertura().isBefore(hoje.minusDays(7));
        return new VagaDtos.Resposta(
                vaga.getId(),
                vaga.getTitulo(),
                vaga.getEmpresa(),
                vaga.getDescricao(),
                vaga.getRequisitos(),
                vaga.getLocalidade(),
                vaga.getLinkCandidatura(),
                vaga.getDataAbertura(),
                vaga.getDataEncerramento(),
                vaga.isSeloEsgVerificado(),
                vaga.getTipoCertificacao(),
                vaga.getLinkComprovante(),
                vaga.isAtiva(),
                vaga.getCriador().getId(),
                vaga.getCriador().getNome(),
                percentual,
                encerraLogo,
                abriuAgora
        );
    }

    private String textoBusca(Vaga vaga) {
        return (valor(vaga.getTitulo()) + " "
                + valor(vaga.getEmpresa()) + " "
                + valor(vaga.getDescricao()) + " "
                + valor(vaga.getRequisitos()) + " "
                + valor(vaga.getLocalidade())).toLowerCase(Locale.ROOT);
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
