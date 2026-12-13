package com.montacargasms.catalogo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

/** La foto va en su propia tabla para que listar el catálogo no cargue las imágenes. */
@Entity
@Table(name = "catalogo_foto")
public class CatalogoFoto {
  @Id
  private Long equipoId;

  @Column(nullable = false, length = 20)
  private String tipo;

  @Lob
  @Column(nullable = false)
  private byte[] datos;

  protected CatalogoFoto() {}

  public CatalogoFoto(Long equipoId, String tipo, byte[] datos) {
    this.equipoId = equipoId;
    this.tipo = tipo;
    this.datos = datos;
  }

  public String getTipo() { return tipo; }
  public byte[] getDatos() { return datos; }
}
