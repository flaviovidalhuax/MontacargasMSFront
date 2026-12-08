package com.montacargasms.config;

import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

/** Todos los errores de la API responden {"mensaje": "..."}. */
@RestControllerAdvice
class ApiExceptionHandler {

  @ExceptionHandler(ResponseStatusException.class)
  ResponseEntity<Map<String, String>> estado(ResponseStatusException e) {
    return ResponseEntity.status(e.getStatusCode()).body(Map.of("mensaje", e.getReason() == null ? "Error." : e.getReason()));
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  ResponseEntity<Map<String, String>> validacion(MethodArgumentNotValidException e) {
    String m = e.getBindingResult().getFieldErrors().stream()
        .findFirst().map(f -> f.getField() + ": " + f.getDefaultMessage()).orElse("Datos inválidos.");
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("mensaje", m));
  }

  @ExceptionHandler(HttpMessageNotReadableException.class)
  ResponseEntity<Map<String, String>> ilegible() {
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("mensaje", "Datos inválidos."));
  }
}
