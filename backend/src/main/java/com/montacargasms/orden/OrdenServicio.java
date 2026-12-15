package com.montacargasms.orden;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
public class OrdenServicio {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, unique = true)
  private Integer numeroOrden;

  private LocalDate fecha;
  private LocalTime horaEntrada;
  private LocalTime horaSalida;

  /** "Cliente" del formato. */
  @Column(nullable = false)
  private String empresa;

  private String servicioRequeridoPor;
  private String marca;
  private String modelo;
  private String serie;
  private String noEquipo;
  private String motor;
  private String llantas;
  private String capacidad;
  private String horometro;

  /** TRABAJANDO o DETENIDO. */
  private String estadoEquipo;

  @Column(columnDefinition = "TEXT")
  private String descripcionFalla;

  @Column(columnDefinition = "TEXT")
  private String accionCorrectiva;

  @Column(columnDefinition = "TEXT")
  private String comentarios;

  private String tecnico;

  @Column(columnDefinition = "MEDIUMTEXT")
  private String firmaTecnico;

  /** Nombre de quien firma el recibo de conformidad. */
  private String firmante;

  @Column(columnDefinition = "MEDIUMTEXT")
  private String firma;

  @Column(nullable = false)
  private String creadoPor;

  @Column(nullable = false)
  private Instant creadoEn = Instant.now();

  protected OrdenServicio() {}

  static OrdenServicio desde(OrdenDto.Solicitud s, int numeroOrden, String usuario) {
    OrdenServicio o = new OrdenServicio();
    o.creadoPor = usuario;
    o.copiar(s, numeroOrden);
    return o;
  }

  /** Reemplaza los datos capturados. No cambia quién la creó ni cuándo. */
  void actualizar(OrdenDto.Solicitud s, int numeroOrden) {
    copiar(s, numeroOrden);
  }

  private void copiar(OrdenDto.Solicitud s, int numeroOrden) {
    OrdenServicio o = this;
    o.numeroOrden = numeroOrden;
    o.fecha = s.fecha();
    o.horaEntrada = s.horaEntrada();
    o.horaSalida = s.horaSalida();
    o.empresa = s.empresa().trim();
    o.servicioRequeridoPor = nulo(s.servicioRequeridoPor());
    o.marca = nulo(s.marca());
    o.modelo = nulo(s.modelo());
    o.serie = nulo(s.serie());
    o.noEquipo = nulo(s.noEquipo());
    o.motor = nulo(s.motor());
    o.llantas = nulo(s.llantas());
    o.capacidad = nulo(s.capacidad());
    o.horometro = nulo(s.horometro());
    o.estadoEquipo = nulo(s.estadoEquipo());
    o.descripcionFalla = nulo(s.descripcionFalla());
    o.accionCorrectiva = nulo(s.accionCorrectiva());
    o.comentarios = nulo(s.comentarios());
    o.tecnico = nulo(s.tecnico());
    o.firmaTecnico = nulo(s.firmaTecnico());
    o.firmante = nulo(s.firmante());
    o.firma = nulo(s.firma());
  }

  private static String nulo(String s) {
    return s == null || s.isBlank() ? null : s.trim();
  }

  public Long getId() { return id; }
  public Integer getNumeroOrden() { return numeroOrden; }
  public LocalDate getFecha() { return fecha; }
  public LocalTime getHoraEntrada() { return horaEntrada; }
  public LocalTime getHoraSalida() { return horaSalida; }
  public String getEmpresa() { return empresa; }
  public String getServicioRequeridoPor() { return servicioRequeridoPor; }
  public String getMarca() { return marca; }
  public String getModelo() { return modelo; }
  public String getSerie() { return serie; }
  public String getNoEquipo() { return noEquipo; }
  public String getMotor() { return motor; }
  public String getLlantas() { return llantas; }
  public String getCapacidad() { return capacidad; }
  public String getHorometro() { return horometro; }
  public String getEstadoEquipo() { return estadoEquipo; }
  public String getDescripcionFalla() { return descripcionFalla; }
  public String getAccionCorrectiva() { return accionCorrectiva; }
  public String getComentarios() { return comentarios; }
  public String getTecnico() { return tecnico; }
  public String getFirmaTecnico() { return firmaTecnico; }
  public String getFirmante() { return firmante; }
  public String getFirma() { return firma; }
  public String getCreadoPor() { return creadoPor; }
  public Instant getCreadoEn() { return creadoEn; }
}
