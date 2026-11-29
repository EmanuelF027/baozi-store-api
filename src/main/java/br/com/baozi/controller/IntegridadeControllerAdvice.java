package br.com.baozi.controller;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class IntegridadeControllerAdvice {
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ProblemDetail conflito(DataIntegrityViolationException erro) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT,
                "Operação incompatível com os vínculos existentes.");
    }
}
