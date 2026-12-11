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
        if (usuarioRepository.count() > 0) {
            return;
        }
        LocalDate hoje = LocalDate.now();

        usuario(
                "Ana Souza",
                "ana@adevi.local",
                "Comunicação, Excel, Atendimento ao cliente",
                StatusCarreira.BUSCANDO_RECOLOCACAO
        );
        usuario(
                "Carlos Lima",
                "carlos@adevi.local",
                "Java, SQL, Spring",
                StatusCarreira.EMPREGADO_BUSCANDO_PROMOCAO
        );
        Usuario marina = usuario(
                "Marina Costa",
                "marina@adevi.local",
                "Recrutamento, ESG, Gestão de pessoas",
                StatusCarreira.EMPREGADO_BUSCANDO_PROMOCAO
        );
        usuario(
                "Coletor ADEVI",
                "scraper@adevi.local",
                "",
                StatusCarreira.BUSCANDO_RECOLOCACAO
        );

        vaga(marina, "Analista de Atendimento", "Aurora Serviços",
                "Primeiro contato com clientes em recolocação e transição. Jornada remota, com escuta e registro de demandas.",
                "Comunicação, Excel, Atendimento ao cliente",
                "Remoto", "https://example.com/vagas/aurora-atendimento",
                hoje.minusDays(1), hoje.plusDays(3),
                false, null, null);
        vaga(marina, "Desenvolvedor Java Júnior", "Estaleiro Digital",
                "API REST e manutenção de sistemas internos. A empresa publica comprovante de certificação ESG.",
                "Java, SQL, Spring",
                "São Paulo — SP", "https://example.com/vagas/estaleiro-java",
                hoje, hoje.plusDays(25),
                true, "ABNT PR 2030", "https://www.abnt.org.br/");
        vaga(marina, "Assistente Administrativo", "Coletivo Norte",
                "Rotina de planilhas, organização de documentos e apoio à equipe de gente e gestão.",
                "Excel, Organização, Comunicação",
                "Híbrido — Recife", "https://example.com/vagas/coletivo-admin",
                hoje.minusDays(12), hoje.plusDays(5),
                false, null, null);
        vaga(marina, "Analista de Dados", "Horizonte Verde",
                "Painéis de indicadores sociais e de clima organizacional para uma empresa certificada Sistema B.",
                "SQL, Excel, Power BI",
                "Remoto", "https://example.com/vagas/horizonte-dados",
                hoje.minusDays(1), hoje.plusDays(30),
                true, "Sistema B", "https://www.sistemab.org/");
        vaga(marina, "Coordenação de Gente e Gestão", "Oficina Inclusiva",
                "Liderar um time pequeno de RH com foco em promoção interna e ambiente de trabalho respeitoso.",
                "Liderança, Comunicação, Excel",
                "Rio de Janeiro — RJ", "https://example.com/vagas/oficina-gente",
                hoje.minusDays(2), hoje.plusDays(2),
                true, "ABNT PR 2030", "https://www.abnt.org.br/");
        vaga(marina, "Pessoa Desenvolvedora Pleno", "Nuvem Justa",
                "Evolução de produto digital com parceria entre engenharia e atendimento. Vaga de promoção interna e contratação externa.",
                "Java, Spring, SQL, Comunicação",
                "Belo Horizonte — MG", "https://example.com/vagas/nuvem-pleno",
                hoje, hoje.plusDays(40),
                true, "Sistema B", "https://www.sistemab.org/");

        curso(marina, "Excel para recolocação profissional", "FGV",
                "Planilhas, organização de dados e leitura de indicadores para quem volta ao mercado.",
                "Excel, Organização",
                "https://educacao-executiva.fgv.br/?ref=adevi-excel", 20);
        curso(marina, "Comunicação assertiva no trabalho", "FGV",
                "Escuta, clareza e conversas difíceis em times que buscam promoção ou recolocação.",
                "Comunicação, Liderança",
                "https://educacao-executiva.fgv.br/?ref=adevi-comunicacao", 16);
        curso(marina, "Informática básica e planilhas", "Fundação Bradesco",
                "Trilha gratuita de informática com ênfase em planilhas para o dia a dia profissional.",
                "Excel, Informática",
                "https://www.ev.org.br/?ref=adevi-planilhas", 30);
        curso(marina, "Introdução a Power BI", "Fundação Bradesco",
                "Primeiros painéis para quem precisa de Power BI nas vagas de dados.",
                "Power BI, Excel",
                "https://www.ev.org.br/?ref=adevi-powerbi", 18);
        curso(marina, "Spring Boot: da API ao emprego", "Udemy",
                "Construção de API REST com Java e Spring, alinhada às vagas de desenvolvimento.",
                "Java, Spring, SQL",
                "https://www.udemy.com/course/spring-boot/?ref=adevi", 24);
        curso(marina, "Liderança para quem busca promoção", "Udemy",
                "Práticas de liderança para quem já está empregado e quer o próximo passo.",
                "Liderança, Comunicação",
                "https://www.udemy.com/course/lideranca/?ref=adevi", 12);
    }

    private Usuario usuario(String nome, String email, String habilidades, StatusCarreira status) {
        Usuario usuario = new Usuario();
        usuario.setNome(nome);
        usuario.setEmail(email);
        usuario.setSenha(SenhaUtil.hash("123456"));
        usuario.setHabilidades(habilidades);
        usuario.setStatusCarreira(status);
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
