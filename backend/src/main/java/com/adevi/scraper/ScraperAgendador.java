package com.adevi.scraper;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ScraperAgendador {

    private static final Logger LOG = LoggerFactory.getLogger(ScraperAgendador.class);

    private final ScraperService scraperService;

    public ScraperAgendador(ScraperService scraperService) {
        this.scraperService = scraperService;
    }

    @Scheduled(cron = "0 0 3 * * *")
    public void coletarDiariamente() {
        LOG.info("Iniciando coleta agendada de cursos FGV e Fundação Bradesco.");
        scraperService.coletar();
    }
}
