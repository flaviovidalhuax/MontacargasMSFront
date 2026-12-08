package com.montacargasms.auth;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

/** Bloquea 15 minutos después de 5 intentos fallidos por IP y usuario. Vive en memoria (una sola instancia). */
@Component
class LimitadorLogin {
  private static final int MAX_FALLOS = 5;
  private static final Duration VENTANA = Duration.ofMinutes(15);

  private record Estado(int fallos, Instant desde) {}

  private final ConcurrentHashMap<String, Estado> estados = new ConcurrentHashMap<>();

  void verificar(String clave) {
    Estado e = estados.get(clave);
    if (e == null) return;
    if (e.desde().plus(VENTANA).isBefore(Instant.now())) {
      estados.remove(clave);
    } else if (e.fallos() >= MAX_FALLOS) {
      throw new ResponseStatusException(HttpStatus.TOO_MANY_REQUESTS, "Demasiados intentos. Espera 15 minutos.");
    }
  }

  void fallo(String clave) {
    if (estados.size() > 10_000) estados.clear();
    estados.merge(clave, new Estado(1, Instant.now()), (a, b) -> new Estado(a.fallos() + 1, a.desde()));
  }

  void exito(String clave) {
    estados.remove(clave);
  }
}
