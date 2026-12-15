package com.montacargasms.catalogo;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OrderColumn;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "catalogo_equipo")
public class CatalogoEquipo {

  @Embeddable
  public record Caracteristica(String nombre, String valor) {}

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, length = 120)
  private String titulo;

  /** VENTA o RENTA. */
  @Column(nullable = false, length = 10)
  private String tipo = "VENTA";

  @Column(columnDefinition = "TEXT")
  private String datosAdicionales;

  @ElementCollection(fetch = FetchType.EAGER)
  @CollectionTable(name = "catalogo_caracteristica", joinColumns = @JoinColumn(name = "equipo_id"))
  @OrderColumn(name = "posicion")
  private List<Caracteristica> caracteristicas = new ArrayList<>();

  @Column(nullable = false)
  private String creadoPor;

  @Column(nullable = false)
  private Instant creadoEn = Instant.now();

  protected CatalogoEquipo() {}

  public CatalogoEquipo(String titulo, String tipo, String datosAdicionales, List<Caracteristica> caracteristicas, String creadoPor) {
    this.titulo = titulo;
    this.tipo = tipo;
    this.datosAdicionales = datosAdicionales;
    this.caracteristicas = new ArrayList<>(caracteristicas);
    this.creadoPor = creadoPor;
  }

  public Long getId() { return id; }
  public String getTitulo() { return titulo; }
  public String getTipo() { return tipo; }
  public String getDatosAdicionales() { return datosAdicionales; }
  public List<Caracteristica> getCaracteristicas() { return caracteristicas; }
}
