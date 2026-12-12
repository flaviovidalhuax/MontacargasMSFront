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
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
public class OrdenServicio {

  @Embeddable
  public record Material(String nombre, BigDecimal cantidad) {}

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

  private String numeroCliente;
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

  /** Tipo de servicio (preventivo, correctivo...). Opcional. */
  private String accion;

  private BigDecimal costo;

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

  @ElementCollection
  @CollectionTable(name = "orden_material", joinColumns = @JoinColumn(name = "orden_id"))
  private List<Material> materiales = new ArrayList<>();

  protected OrdenServicio() {}

  static OrdenServicio desde(OrdenDto.Solicitud s, int numeroOrden, String usuario) {
    OrdenServicio o = new OrdenServicio();
    o.numeroOrden = numeroOrden;
    o.fecha = s.fecha();
    o.horaEntrada = s.horaEntrada();
    o.horaSalida = s.horaSalida();
    o.empresa = s.empresa().trim();
    o.numeroCliente = nulo(s.numeroCliente());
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
    o.accion = nulo(s.accion());
    o.costo = s.costo();
    o.tecnico = nulo(s.tecnico());
    o.firmaTecnico = nulo(s.firmaTecnico());
    o.firmante = nulo(s.firmante());
    o.firma = nulo(s.firma());
    o.creadoPor = usuario;
    if (s.materiales() != null) {
      s.materiales().forEach(m -> o.materiales.add(new Material(m.nombre().trim(), m.cantidad())));
    }
    return o;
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
  public String getNumeroCliente() { return numeroCliente; }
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
  public String getAccion() { return accion; }
  public BigDecimal getCosto() { return costo; }
  public String getTecnico() { return tecnico; }
  public String getFirmaTecnico() { return firmaTecnico; }
  public String getFirmante() { return firmante; }
  public String getFirma() { return firma; }
  public String getCreadoPor() { return creadoPor; }
  public Instant getCreadoEn() { return creadoEn; }
  public List<Material> getMateriales() { return materiales; }
}
