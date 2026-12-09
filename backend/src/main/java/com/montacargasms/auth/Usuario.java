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

  @Column(unique = true, length = 150)
  private String correo;

  @Column(nullable = false, length = 100)
  private String claveHash;

  @Column(nullable = false)
  private Instant creadoEn = Instant.now();

  protected Usuario() {}

  public Usuario(String nombre, String correo, String claveHash) {
    this.nombre = nombre;
    this.correo = correo;
    this.claveHash = claveHash;
  }

  public Long getId() { return id; }
  public String getNombre() { return nombre; }
  public String getCorreo() { return correo; }
  public void setClaveHash(String claveHash) { this.claveHash = claveHash; }
  public String getClaveHash() { return claveHash; }
}
