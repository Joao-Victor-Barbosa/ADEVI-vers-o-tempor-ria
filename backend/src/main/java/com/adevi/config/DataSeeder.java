package com.adevi.config;

import com.adevi.model.Curso;
import com.adevi.model.StatusCarreira;
import com.adevi.model.Usuario;
import com.adevi.model.Vaga;
import com.adevi.repository.CursoRepository;
import com.adevi.repository.UsuarioRepository;
import com.adevi.repository.VagaRepository;
import com.adevi.service.SenhaUtil;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataSeeder implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final VagaRepository vagaRepository;
    private final CursoRepository cursoRepository;

    public DataSeeder(UsuarioRepository usuarioRepository, VagaRepository vagaRepository, CursoRepository cursoRepository) {
        this.usuarioRepository = usuarioRepository;
        this.vagaRepository = vagaRepository;
        this.cursoRepository = cursoRepository;
    }

    @Override
    public void run(String... args) {
        garantirMasterBarbosa();
        if (usuarioRepository.count() > 1) {
            return;
        }
        LocalDate hoje = LocalDate.now();

        usuario(
                "Ana Souza",
                "ana@adevi.local",
                "Comunicação, Excel, Atendimento ao cliente",
                StatusCarreira.BUSCANDO_RECOLOCACAO,
                false,
                "123456"
        );
        usuario(
                "Carlos Lima",
                "carlos@adevi.local",
                "Java, SQL, Spring",
                StatusCarreira.EMPREGADO_BUSCANDO_PROMOCAO,
                false,
                "123456"
        );
        Usuario marina = usuario(
                "Marina Costa",
                "marina@adevi.local",
                "Recrutamento, ESG, Gestão de pessoas",
                StatusCarreira.EMPREGADO_BUSCANDO_PROMOCAO,
                false,
                "123456"
        );
        usuario(
                "Coletor ADEVI",
                "scraper@adevi.local",
                "",
                StatusCarreira.BUSCANDO_RECOLOCACAO,
                false,
                "123456"
        );

        vaga(marina, "Analista de Suporte - Atendimento ao Cliente", "Gupy",
                "Atendimento remoto B2B/B2C na plataforma Gupy: resolução na primeira interação, triagem e base de conhecimento.",
                "Comunicação, Excel, Atendimento ao cliente",
                "Remoto", "https://vempra.gupy.io/jobs/12589128",
                hoje.minusDays(1), hoje.plusDays(20),
                false, null, null);
        vaga(marina, "Desenvolvedor Java Jr / Trainee (Microserviços)", "Autbank",
                "Desenvolver microserviços em Java com Spring Boot, APIs REST, Maven, Git e SQL Server. Vaga real no Gupy.",
                "Java, SQL, Spring",
                "São Paulo — SP (híbrido)", "https://autbank.gupy.io/jobs/12928737?jobBoardSource=gupy_public_page",
                hoje, hoje.plusDays(25),
                true, "ABNT PR 2030", "https://www.abnt.org.br/");
        vaga(marina, "Assistente Administrativo de Serviços de TI (PcD)", "Softplan",
                "Rotinas administrativas remotas em TI: planilhas, relatórios, suporte à gestão e organização de demandas.",
                "Excel, Organização, Comunicação",
                "Remoto", "https://softplan.gupy.io/jobs/12972064",
                hoje.minusDays(3), hoje.plusDays(18),
                false, null, null);
        vaga(marina, "Analista de Dados PL", "Hitss",
                "Dashboards financeiros e operacionais com Power BI, DAX, Power Query e SQL. Vaga real no Gupy.",
                "SQL, Excel, Power BI",
                "Remoto", "https://globalhitss.gupy.io/jobs/12879707",
                hoje.minusDays(1), hoje.plusDays(30),
                true, "Sistema B", "https://www.sistemab.org/");
        vaga(marina, "Analista de Gente e Gestão", "Gomes de Matos Consultoria",
                "RH generalista: recrutamento, treinamento, clima organizacional e indicadores de gente.",
                "Liderança, Comunicação, Excel",
                "Fortaleza — CE", "https://gomesdematos.gupy.io/jobs/12968507",
                hoje.minusDays(2), hoje.plusDays(15),
                true, "ABNT PR 2030", "https://www.abnt.org.br/");
        vaga(marina, "Engenharia de Software Backend Java/Kotlin Jr", "Itaú Unibanco",
                "Microserviços Java/Kotlin, APIs, AWS e CI/CD no time Shared Experience IBBA. Candidatura direta no Gupy.",
                "Java, Spring, SQL, Comunicação",
                "São Paulo — SP (híbrido)", "https://vemproitau.gupy.io/jobs/12863024?jobBoardSource=gupy_public_page",
                hoje, hoje.plusDays(40),
                true, "Sistema B", "https://www.sistemab.org/");

        curso(marina, "Excel para Ciência de Dados – Básico", "FGV",
                "Planilhas, fórmulas, gráficos e tabelas dinâmicas. Página direta do curso gratuito FGV.",
                "Excel, Organização",
                "https://cursosgratuitos.fgv.br/curso/excel-para-ciencia-de-dados-basico", 15);
        curso(marina, "Storytelling e Técnicas de Apresentação", "FGV",
                "Comunicação, assertividade e apresentações. Página direta do curso gratuito FGV.",
                "Comunicação, Liderança",
                "https://cursosgratuitos.fgv.br/curso/storytelling-e-tecnicas-de-apresentacao-conceitos-gerais-de-comunicacao", 16);
        curso(marina, "Excel na Prática", "Fundação Bradesco",
                "Curso gratuito da Escola Virtual: planilhas, funções e gráficos. Link direto da ficha do curso.",
                "Excel, Informática",
                "https://www.ev.org.br/cursos/excel-na-pratica", 16);
        curso(marina, "Comunicação Escrita: Ortografia, Gramática e Texto", "Fundação Bradesco",
                "Escrita profissional clara para e-mails e documentos. Link direto da ficha do curso na Escola Virtual.",
                "Comunicação, Organização",
                "https://www.ev.org.br/cursos/comunicacao_escrita", 20);
        curso(marina, "Introdução ao Power BI", "Microsoft Learn",
                "Trilha oficial Microsoft para relatórios e painéis — abre direto na formação.",
                "Power BI, Excel",
                "https://learn.microsoft.com/pt-br/training/paths/get-started-power-bi/", 4);
        curso(marina, "Spring Boot Expert: JPA, REST e AWS", "Udemy",
                "API REST com Java e Spring Boot. Página direta do curso na Udemy.",
                "Java, Spring, SQL",
                "https://www.udemy.com/course/spring-boot-expert/", 58);
        curso(marina, "Liderança e Gestão de Pessoas", "Udemy",
                "Liderança e comunicação para promoção. Página direta do curso na Udemy.",
                "Liderança, Comunicação",
                "https://www.udemy.com/course/lideranca-gestao-de-pessoas-completo-mba/", 11);
    }

    private void garantirMasterBarbosa() {
        usuarioRepository.findByEmailIgnoreCase("Barbosa").ifPresentOrElse(existente -> {
            existente.setNome("Barbosa");
            existente.setEmail("Barbosa");
            existente.setSenha(SenhaUtil.hash("123456789"));
            existente.setMaster(true);
            if (existente.getStatusCarreira() == null) {
                existente.setStatusCarreira(StatusCarreira.EMPREGADO_BUSCANDO_PROMOCAO);
            }
            usuarioRepository.save(existente);
        }, () -> usuario(
                "Barbosa",
                "Barbosa",
                "Gestão, ESG, Liderança",
                StatusCarreira.EMPREGADO_BUSCANDO_PROMOCAO,
                true,
                "123456789"
        ));
    }

    private Usuario usuario(String nome, String email, String habilidades, StatusCarreira status, boolean master, String senha) {
        Usuario usuario = new Usuario();
        usuario.setNome(nome);
        usuario.setEmail(email);
        usuario.setSenha(SenhaUtil.hash(senha));
        usuario.setHabilidades(habilidades);
        usuario.setStatusCarreira(status);
        usuario.setMaster(master);
        return usuarioRepository.save(usuario);
    }

    private void vaga(
            Usuario criador,
            String titulo,
            String empresa,
            String descricao,
            String requisitos,
            String localidade,
            String link,
            LocalDate abertura,
            LocalDate encerramento,
            boolean selo,
            String certificacao,
            String comprovante
    ) {
        Vaga vaga = new Vaga();
        vaga.setTitulo(titulo);
        vaga.setEmpresa(empresa);
        vaga.setDescricao(descricao);
        vaga.setRequisitos(requisitos);
        vaga.setLocalidade(localidade);
        vaga.setLinkCandidatura(link);
        vaga.setDataAbertura(abertura);
        vaga.setDataEncerramento(encerramento);
        vaga.setSeloEsgVerificado(selo);
        vaga.setTipoCertificacao(certificacao);
        vaga.setLinkComprovante(comprovante);
        vaga.setAtiva(true);
        vaga.setCriador(criador);
        vagaRepository.save(vaga);
    }

    private void curso(
            Usuario criador,
            String titulo,
            String instituicao,
            String descricao,
            String habilidades,
            String link,
            int carga
    ) {
        Curso curso = new Curso();
        curso.setTitulo(titulo);
        curso.setInstituicao(instituicao);
        curso.setDescricao(descricao);
        curso.setHabilidadesEnsinadas(habilidades);
        curso.setLinkAfiliado(link);
        curso.setCargaHoraria(carga);
        curso.setOrigem("manual");
        curso.setCriador(criador);
        cursoRepository.save(curso);
    }
}
