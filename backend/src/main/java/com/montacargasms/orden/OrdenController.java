package com.montacargasms.orden;

import com.montacargasms.orden.OrdenDto.Detalle;
import com.montacargasms.orden.OrdenDto.MaterialDto;
import com.montacargasms.orden.OrdenDto.Solicitud;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/ordenes")
class OrdenController {

  private static final String PREFIJO_FIRMA = "data:image/png;base64,";

  private final OrdenRepository ordenes;

  OrdenController(OrdenRepository ordenes) {
    this.ordenes = ordenes;
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  Detalle crear(@Valid @RequestBody Solicitud s, @AuthenticationPrincipal Jwt jwt) {
    validarFirma(s.firma());
    validarFirma(s.firmaTecnico());

    // Si no se captura número de orden, se asigna el siguiente al más alto que exista.
    Integer numero = s.numeroOrden();
    if (numero == null) {
      Integer max = ordenes.maxNumeroOrden();
      numero = (max == null ? 0 : max) + 1;
    } else if (ordenes.existsByNumeroOrden(numero)) {
      throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe la orden " + numero + ".");
    }
    try {
      return aDetalle(ordenes.saveAndFlush(OrdenServicio.desde(s, numero, jwt.getSubject())));
    } catch (DataIntegrityViolationException e) {
      throw new ResponseStatusException(HttpStatus.CONFLICT, "Ese número de orden ya existe. Intenta de nuevo.");
    }
  }

  @GetMapping
  List<OrdenResumen> listar(@RequestParam(defaultValue = "") String q) {
    String busqueda = q.trim().replace("%", "").replace("_", "").replace("\\", "");
    if (busqueda.length() > 60) busqueda = busqueda.substring(0, 60);
    return ordenes.buscar(busqueda, PageRequest.of(0, 100));
  }

  @GetMapping("/{id}")
  Detalle obtener(@PathVariable Long id) {
    return ordenes.findById(id).map(OrdenController::aDetalle)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe la orden."));
  }

  private static void validarFirma(String firma) {
    if (firma != null && !firma.isBlank() && !firma.startsWith(PREFIJO_FIRMA)) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La firma debe ser una imagen PNG.");
    }
  }

  private static Detalle aDetalle(OrdenServicio o) {
    return new Detalle(o.getId(), o.getNumeroOrden(), o.getFecha(), o.getHoraEntrada(), o.getHoraSalida(),
        o.getEmpresa(), o.getNumeroCliente(), o.getServicioRequeridoPor(), o.getMarca(), o.getModelo(), o.getSerie(),
        o.getNoEquipo(), o.getMotor(), o.getLlantas(), o.getCapacidad(), o.getHorometro(), o.getEstadoEquipo(),
        o.getDescripcionFalla(), o.getAccionCorrectiva(), o.getComentarios(), o.getAccion(), o.getCosto(),
        o.getMateriales().stream().map(m -> new MaterialDto(m.nombre(), m.cantidad())).toList(),
        o.getTecnico(), o.getFirmaTecnico(), o.getFirmante(), o.getFirma(), o.getCreadoPor(), o.getCreadoEn());
  }
}
