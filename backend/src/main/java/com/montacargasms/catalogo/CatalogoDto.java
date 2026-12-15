package com.montacargasms.catalogo;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.util.List;

public final class CatalogoDto {
  private CatalogoDto() {}

  public record Caracteristica(
      @NotBlank @Size(max = 80) String nombre,
      @NotBlank @Size(max = 500) String valor) {}

  public record Solicitud(
      @NotBlank @Size(max = 120) String titulo,
      @Pattern(regexp = "VENTA|RENTA", message = "el tipo debe ser VENTA o RENTA") String tipo,
      @Size(max = 3000) String datosAdicionales,
      @Size(min = 1, max = 20, message = "agrega de 1 a 20 características") List<@Valid Caracteristica> caracteristicas) {}

  public record Card(Long id, String titulo, String tipo, String datosAdicionales, List<Caracteristica> caracteristicas) {}
}
