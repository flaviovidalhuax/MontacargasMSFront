package com.montacargasms.orden;

import com.montacargasms.orden.OrdenDto.Detalle;
import com.montacargasms.orden.OrdenDto.MaterialDto;
import com.montacargasms.orden.OrdenDto.Resumen;
import com.montacargasms.orden.OrdenDto.Solicitud;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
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
    if (!s.firma().startsWith(PREFIJO_FIRMA)) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La firma debe ser una imagen PNG.");
    }
    var materiales = s.materiales().stream()
        .map(m -> new OrdenServicio.Material(m.nombre().trim(), m.cantidad()))
        .toList();
    var orden = new OrdenServicio(blancoANulo(s.numeroCliente()), s.empresa().trim(), s.accion().trim(),
        blancoANulo(s.actividades()), s.costo(), s.firmante().trim(), s.firma(), jwt.getSubject(), materiales);
    return aDetalle(ordenes.save(orden));
  }

  @GetMapping
  List<Resumen> listar() {
    return ordenes.findTop100ByOrderByCreadoEnDesc().stream()
        .map(r -> new Resumen(r.getId(), r.getNumeroCliente(), r.getEmpresa(), r.getAccion(), r.getCosto(),
            r.getCreadoPor(), r.getCreadoEn()))
        .toList();
  }

  @GetMapping("/{id}")
  Detalle obtener(@PathVariable Long id) {
    return ordenes.findById(id).map(OrdenController::aDetalle)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe la orden."));
  }

  private static String blancoANulo(String s) {
    return s == null || s.isBlank() ? null : s.trim();
  }

  private static Detalle aDetalle(OrdenServicio o) {
    return new Detalle(o.getId(), o.getNumeroCliente(), o.getEmpresa(), o.getAccion(), o.getActividades(),
        o.getCosto(), o.getMateriales().stream().map(m -> new MaterialDto(m.nombre(), m.cantidad())).toList(),
        o.getFirmante(), o.getFirma(), o.getCreadoPor(), o.getCreadoEn());
  }
}
