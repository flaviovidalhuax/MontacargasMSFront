package com.montacargasms.orden;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public final class OrdenDto {
  private OrdenDto() {}

  public record MaterialDto(
      @NotBlank @Size(max = 150) String nombre,
      @DecimalMin("0") BigDecimal cantidad) {}

  public record Solicitud(
      @Min(1) @Max(99_999_999) Integer numeroOrden,
      LocalDate fecha,
      LocalTime horaEntrada,
      LocalTime horaSalida,
      @NotBlank @Size(max = 150) String empresa,
      @Size(max = 40) String numeroCliente,
      @Size(max = 150) String servicioRequeridoPor,
      @Size(max = 80) String marca,
      @Size(max = 80) String modelo,
      @Size(max = 80) String serie,
      @Size(max = 80) String noEquipo,
      @Size(max = 80) String motor,
      @Size(max = 80) String llantas,
      @Size(max = 40) String capacidad,
      @Size(max = 40) String horometro,
      @Pattern(regexp = "TRABAJANDO|DETENIDO") String estadoEquipo,
      @Size(max = 5000) String descripcionFalla,
      @Size(max = 5000) String accionCorrectiva,
      @Size(max = 5000) String comentarios,
      @Size(max = 40) String accion,
      @DecimalMin("0") BigDecimal costo,
      @Size(max = 50) List<@Valid MaterialDto> materiales,
      @Size(max = 150) String tecnico,
      @Size(max = 700_000) String firmaTecnico,
      @Size(max = 150) String firmante,
      @Size(max = 700_000) String firma) {}

  public record Detalle(
      Long id,
      Integer numeroOrden,
      LocalDate fecha,
      LocalTime horaEntrada,
      LocalTime horaSalida,
      String empresa,
      String numeroCliente,
      String servicioRequeridoPor,
      String marca,
      String modelo,
      String serie,
      String noEquipo,
      String motor,
      String llantas,
      String capacidad,
      String horometro,
      String estadoEquipo,
      String descripcionFalla,
      String accionCorrectiva,
      String comentarios,
      String accion,
      BigDecimal costo,
      List<MaterialDto> materiales,
      String tecnico,
      String firmaTecnico,
      String firmante,
      String firma,
      String creadoPor,
      Instant creadoEn) {}
}
