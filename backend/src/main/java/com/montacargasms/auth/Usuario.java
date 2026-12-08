package com.montacargasms.auth;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.Instant;

@Entity
public class Usuario {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, unique = true, length = 60)
  private String nombre;

  @Column(nullable = false, length = 100)
  private String claveHash;

  @Column(nullable = false)
  private Instant creadoEn = Instant.now();

  protected Usuario() {}

  public Usuario(String nombre, String claveHash) {
    this.nombre = nombre;
    this.claveHash = claveHash;
  }

  public String getNombre() { return nombre; }
  public String getClaveHash() { return claveHash; }
}
