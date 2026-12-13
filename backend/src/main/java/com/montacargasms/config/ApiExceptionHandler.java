package com.montacargasms.config;

import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import org.springframework.web.multipart.support.MissingServletRequestPartException;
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

  @ExceptionHandler(MaxUploadSizeExceededException.class)
  ResponseEntity<Map<String, String>> archivoGrande() {
    return ResponseEntity.status(HttpStatus.PAYLOAD_TOO_LARGE).body(Map.of("mensaje", "La foto es demasiado grande (máximo 5 MB)."));
  }

  @ExceptionHandler(MissingServletRequestPartException.class)
  ResponseEntity<Map<String, String>> faltaParte() {
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("mensaje", "Faltan la foto o los datos del equipo."));
  }

  @ExceptionHandler(HttpMessageNotReadableException.class)
  ResponseEntity<Map<String, String>> ilegible() {
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("mensaje", "Datos inválidos."));
  }
}
