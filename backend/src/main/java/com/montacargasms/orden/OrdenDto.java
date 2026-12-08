package com.montacargasms.orden;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public final class OrdenDto {
  private OrdenDto() {}

  public record MaterialDto(
      @NotBlank @Size(max = 150) String nombre,
      @DecimalMin("0") BigDecimal cantidad) {}

  public record Solicitud(
      @Size(max = 40) String numeroCliente,
      @NotBlank @Size(max = 150) String empresa,
      @NotBlank @Size(max = 40) String accion,
      @Size(max = 5000) String actividades,
      @DecimalMin("0") BigDecimal costo,
      @NotNull @Size(max = 50) List<@Valid MaterialDto> materiales,
      @NotBlank @Size(max = 150) String firmante,
      @NotBlank @Size(max = 700_000) String firma) {}

  public record Detalle(
      Long id, String numeroCliente, String empresa, String accion, String actividades, BigDecimal costo,
      List<MaterialDto> materiales, String firmante, String firma, String creadoPor, Instant creadoEn) {}

  public record Resumen(
      Long id, String numeroCliente, String empresa, String accion, BigDecimal costo, String creadoPor,
      Instant creadoEn) {}
}
