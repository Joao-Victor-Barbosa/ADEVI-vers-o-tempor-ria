package com.adevi.config;

import com.adevi.dto.MensagemErro;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<MensagemErro> status(ResponseStatusException ex) {
        String motivo = ex.getReason() == null ? "Requisição inválida." : ex.getReason();
        return ResponseEntity.status(ex.getStatusCode()).body(new MensagemErro(motivo));
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<MensagemErro> integridade(DataIntegrityViolationException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new MensagemErro("Não foi possível salvar: e-mail ou link já cadastrado, ou vínculo inválido."));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<MensagemErro> corpoInvalido(HttpMessageNotReadableException ex) {
        return ResponseEntity.badRequest()
                .body(new MensagemErro("JSON inválido. Confira datas (aaaa-mm-dd) e os campos obrigatórios."));
    }
}
