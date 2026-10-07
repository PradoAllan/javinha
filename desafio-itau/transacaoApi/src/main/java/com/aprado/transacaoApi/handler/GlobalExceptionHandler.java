package com.aprado.transacaoApi.handler;

import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.http.ResponseEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.http.converter.HttpMessageNotReadableException;

@RestControllerAdvice 
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Void> transacaoNotValid(MethodArgumentNotValidException e) {
        // aqui faz sentido informarmos o objeto que ele tentou desserializar?
        // Isto é, faz sentido printar o objeto?
        FieldError error = e.getFieldError();
        log.warn("Nao foi possivel processar a transacao.");
        log.warn(error.getDefaultMessage());
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT).build();
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Void> transacaoNotReadable(HttpMessageNotReadableException e) {
        // Aqui faz sentido informar alguma coisa referente a requisição do cliente?
        log.warn("Nao foi possivel compreender a requisicao do cliente.");
        log.warn(e.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    }
}
