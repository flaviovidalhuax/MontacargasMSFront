package com.montacargasms.orden;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
public class OrdenServicio {

  @Embeddable
  public record Material(String nombre, BigDecimal cantidad) {}

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String numeroCliente;

  @Column(nullable = false)
  private String empresa;

  @Column(nullable = false)
  private String accion;

  @Column(columnDefinition = "TEXT")
  private String actividades;

  private BigDecimal costo;

  @Column(nullable = false)
  private String firmante;

  /** Imagen PNG de la firma como data URL. */
  @Column(nullable = false, columnDefinition = "MEDIUMTEXT")
  private String firma;

  @Column(nullable = false)
  private String creadoPor;

  @Column(nullable = false)
  private Instant creadoEn = Instant.now();

  @ElementCollection
  @CollectionTable(name = "orden_material", joinColumns = @JoinColumn(name = "orden_id"))
  private List<Material> materiales = new ArrayList<>();

  protected OrdenServicio() {}

  public OrdenServicio(String numeroCliente, String empresa, String accion, String actividades, BigDecimal costo,
      String firmante, String firma, String creadoPor, List<Material> materiales) {
    this.numeroCliente = numeroCliente;
    this.empresa = empresa;
    this.accion = accion;
    this.actividades = actividades;
    this.costo = costo;
    this.firmante = firmante;
    this.firma = firma;
    this.creadoPor = creadoPor;
    this.materiales = new ArrayList<>(materiales);
  }

  public Long getId() { return id; }
  public String getNumeroCliente() { return numeroCliente; }
  public String getEmpresa() { return empresa; }
  public String getAccion() { return accion; }
  public String getActividades() { return actividades; }
  public BigDecimal getCosto() { return costo; }
  public String getFirmante() { return firmante; }
  public String getFirma() { return firma; }
  public String getCreadoPor() { return creadoPor; }
  public Instant getCreadoEn() { return creadoEn; }
  public List<Material> getMateriales() { return materiales; }
}
