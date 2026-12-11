package com.adevi.scraper;

import com.adevi.model.Curso;
import com.adevi.model.StatusCarreira;
import com.adevi.model.Usuario;
import com.adevi.repository.CursoRepository;
import com.adevi.repository.UsuarioRepository;
import com.adevi.service.SenhaUtil;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

@Service
public class ScraperService {

    private static final Logger LOG = LoggerFactory.getLogger(ScraperService.class);
    private static final String URL_FGV = "https://cursosgratuitos.fgv.br/";
    private static final String URL_BRADESCO = "https://www.ev.org.br/cursos";
    private static final int LIMITE_POR_FONTE = 12;

    private final CursoRepository cursoRepository;
    private final UsuarioRepository usuarioRepository;

    public ScraperService(CursoRepository cursoRepository, UsuarioRepository usuarioRepository) {
        this.cursoRepository = cursoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional
    public ResultadoScraper coletar() {
        Usuario criador = garantirColetor();
        Coleta fgv = coletarPagina(
                "FGV",
                URL_FGV,
                criador,
                "Gestão, Liderança, Desenvolvimento profissional"
        );
        Coleta bradesco = coletarPagina(
                "Fundação Bradesco",
                URL_BRADESCO,
                criador,
                "Informática, Excel, Desenvolvimento profissional"
        );
        String detalhe = "FGV (" + URL_FGV + "): " + fgv.resumo()
                + " Fundação Bradesco (" + URL_BRADESCO + "): " + bradesco.resumo();
        LOG.info("Coleta ADEVI concluída. {}", detalhe);
        return new ResultadoScraper(fgv.novos(), bradesco.novos(), detalhe);
    }

    private Coleta coletarPagina(String instituicao, String url, Usuario criador, String habilidadesPadrao) {
        try {
            Document documento = Jsoup.connect(url)
                    .userAgent("ADEVI-EducationalBot/1.0 (localhost; coleta academica de cursos)")
                    .timeout(20000)
                    .followRedirects(true)
                    .ignoreContentType(true)
                    .get();
            int analisados = 0;
            int novos = 0;
            int jaExistentes = 0;
            Set<String> vistosNestaExecucao = new HashSet<>();
            for (Element ancora : documento.select("a[href]")) {
                String href = ancora.absUrl("href");
                String titulo = ancora.text().replaceAll("\\s+", " ").trim();
                if (href.isBlank() || titulo.length() < 12 || titulo.length() > 160) {
                    continue;
                }
                String combinado = (href + " " + titulo).toLowerCase(Locale.ROOT);
                if (!combinado.contains("curso") && !combinado.contains("trilha") && !combinado.contains("capacit")) {
                    continue;
                }
                // Mantém só links de página do curso (evita home/catálogo genérico).
                if (!pareceLinkDiretoDeCurso(href)) {
                    continue;
                }
                if (!vistosNestaExecucao.add(href)) {
                    continue;
                }
                analisados++;
                if (cursoRepository.existsByLinkAfiliado(href)) {
                    jaExistentes++;
                    continue;
                }
                Curso curso = new Curso();
                curso.setTitulo(titulo);
                curso.setInstituicao(instituicao);
                curso.setDescricao("Curso coletado automaticamente de " + instituicao + " para complementar habilidades de empregabilidade.");
                curso.setHabilidadesEnsinadas(habilidadesPadrao);
                curso.setLinkAfiliado(href);
                curso.setCargaHoraria(null);
                curso.setOrigem("scraper");
                curso.setCriador(criador);
                cursoRepository.save(curso);
                novos++;
                if (novos >= LIMITE_POR_FONTE) {
                    break;
                }
            }
            return new Coleta(novos, analisados + " links de curso analisados, " + novos + " novos, " + jaExistentes + " já existentes (não duplicados).");
        } catch (Exception ex) {
            LOG.warn("Falha ao coletar cursos de {}: {}", instituicao, ex.getMessage());
            return new Coleta(0, "falha na coleta (" + ex.getMessage() + "). Os cursos de demonstração continuam disponíveis.");
        }
    }

    private Usuario garantirColetor() {
        return usuarioRepository.findByEmail("scraper@adevi.local").orElseGet(() -> {
            Usuario coletor = new Usuario();
            coletor.setNome("Coletor ADEVI");
            coletor.setEmail("scraper@adevi.local");
            coletor.setSenha(SenhaUtil.hash("123456"));
            coletor.setHabilidades("");
            coletor.setStatusCarreira(StatusCarreira.BUSCANDO_RECOLOCACAO);
            return usuarioRepository.save(coletor);
        });
    }

    private boolean pareceLinkDiretoDeCurso(String href) {
        String limpo = href.split("#")[0].split("\\?")[0].toLowerCase(Locale.ROOT);
        if (limpo.endsWith("/")) {
            limpo = limpo.substring(0, limpo.length() - 1);
        }
        if (limpo.equals("https://educacao-executiva.fgv.br")
                || limpo.equals("https://educacao-executiva.fgv.br/cursos")
                || limpo.equals("https://educacao-executiva.fgv.br/cursos/online")
                || limpo.equals("https://educacao-executiva.fgv.br/cursos/gratuitos")
                || limpo.equals("https://cursosgratuitos.fgv.br")
                || limpo.equals("https://www.ev.org.br")
                || limpo.equals("https://www.ev.org.br/cursos")
                || limpo.equals("https://ev.org.br")
                || limpo.equals("https://ev.org.br/cursos")) {
            return false;
        }
        boolean fgvCurso = limpo.contains("cursosgratuitos.fgv.br/curso/");
        boolean paginaCurso = limpo.contains("/cursos/") && limpo.split("/").length >= 5;
        return fgvCurso || paginaCurso;
    }

    private record Coleta(int novos, String resumo) {
    }
}
