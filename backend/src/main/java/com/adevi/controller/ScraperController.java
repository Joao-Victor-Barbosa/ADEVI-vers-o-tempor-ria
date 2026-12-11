package com.adevi.controller;

import com.adevi.scraper.ResultadoScraper;
import com.adevi.scraper.ScraperService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/scraper")
@CrossOrigin(origins = "http://localhost:5173")
public class ScraperController {

    private final ScraperService scraperService;

    public ScraperController(ScraperService scraperService) {
        this.scraperService = scraperService;
    }

    @PostMapping("/executar")
    public ResultadoScraper executar() {
        return scraperService.coletar();
    }
}
