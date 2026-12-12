package com.montacargasms.orden;

import java.time.Instant;
import java.time.LocalDate;

/** Fila de la lista de órdenes. No incluye las firmas (columnas grandes). */
public record OrdenResumen(
    Long id,
    Integer numeroOrden,
    String empresa,
    LocalDate fecha,
    String marca,
    String modelo,
    String serie,
    String estadoEquipo,
    String tecnico,
    Instant creadoEn) {}
