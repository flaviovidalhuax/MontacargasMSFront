package com.montacargasms.auth;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;

/** Guarda solo el hash SHA-256 del token; el token en sí viaja únicamente en el correo. */
@Entity
@Table(name = "token_recuperacion")
public class TokenRecuperacion {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private Long usuarioId;

  @Column(nullable = false, unique = true, length = 64)
  private String tokenHash;

  @Column(nullable = false)
  private Instant expiraEn;

  @Column(nullable = false)
  private Instant creadoEn = Instant.now();

  protected TokenRecuperacion() {}

  public TokenRecuperacion(Long usuarioId, String tokenHash, Instant expiraEn) {
    this.usuarioId = usuarioId;
    this.tokenHash = tokenHash;
    this.expiraEn = expiraEn;
  }

  public Long getUsuarioId() { return usuarioId; }
  public Instant getExpiraEn() { return expiraEn; }
}
