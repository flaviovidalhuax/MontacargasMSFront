package com.montacargasms.orden;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrdenRepository extends JpaRepository<OrdenServicio, Long> {

  /** Proyección: no carga la firma (columna grande) al listar. */
  interface Resumen {
    Long getId();
    String getNumeroCliente();
    String getEmpresa();
    String getAccion();
    BigDecimal getCosto();
    String getCreadoPor();
    Instant getCreadoEn();
  }

  List<Resumen> findTop100ByOrderByCreadoEnDesc();
}
