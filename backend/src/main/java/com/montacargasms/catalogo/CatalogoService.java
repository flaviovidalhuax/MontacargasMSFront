package com.montacargasms.catalogo;

import com.montacargasms.catalogo.CatalogoDto.Card;
import com.montacargasms.catalogo.CatalogoDto.Solicitud;
import java.io.IOException;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

@Service
class CatalogoService {
  private static final long MAX_FOTO = 5L * 1024 * 1024;

  private final CatalogoEquipoRepository equipos;
  private final CatalogoFotoRepository fotos;

  CatalogoService(CatalogoEquipoRepository equipos, CatalogoFotoRepository fotos) {
    this.equipos = equipos;
    this.fotos = fotos;
  }

  @Transactional(readOnly = true)
  List<Card> listar(String tipo) {
    var lista = tipo == null || tipo.isBlank()
        ? equipos.findAllByOrderByIdAsc()
        : equipos.findAllByTipoOrderByIdAsc(validarTipo(tipo));
    return lista.stream().map(CatalogoService::aCard).toList();
  }

  @Transactional
  Card crear(Solicitud s, MultipartFile foto, String usuario) {
    if (foto.isEmpty()) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Falta la foto.");
    }
    if (foto.getSize() > MAX_FOTO) {
      throw new ResponseStatusException(HttpStatus.PAYLOAD_TOO_LARGE, "La foto es demasiado grande (máximo 5 MB).");
    }
    byte[] bytes;
    try {
      bytes = foto.getBytes();
    } catch (IOException e) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No se pudo leer la foto.");
    }
    // El tipo se deduce del contenido, no del nombre ni del tipo que declara el navegador.
    String tipo = tipoImagen(bytes);
    if (tipo == null) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La foto debe ser JPG, PNG o WEBP.");
    }

    var caracteristicas = s.caracteristicas().stream()
        .map(c -> new CatalogoEquipo.Caracteristica(c.nombre().trim(), c.valor().trim()))
        .toList();
    String extra = s.datosAdicionales() == null || s.datosAdicionales().isBlank() ? null : s.datosAdicionales().trim();
    CatalogoEquipo e = equipos.save(new CatalogoEquipo(s.titulo().trim(), validarTipo(s.tipo()), extra, caracteristicas, usuario));
    fotos.save(new CatalogoFoto(e.getId(), tipo, bytes));
    return aCard(e);
  }

  @Transactional
  void borrar(Long id) {
    if (!equipos.existsById(id)) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe ese equipo.");
    }
    fotos.deleteById(id);
    equipos.deleteById(id);
  }

  @Transactional(readOnly = true)
  CatalogoFoto foto(Long id) {
    return fotos.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No hay foto."));
  }

  /** Sin tipo se toma VENTA, como las cards anteriores a las rentas. */
  private static String validarTipo(String tipo) {
    String t = tipo == null || tipo.isBlank() ? "VENTA" : tipo.trim().toUpperCase();
    if (!t.equals("VENTA") && !t.equals("RENTA")) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El tipo debe ser VENTA o RENTA.");
    }
    return t;
  }

  private static Card aCard(CatalogoEquipo e) {
    return new Card(e.getId(), e.getTitulo(), e.getTipo(), e.getDatosAdicionales(),
        e.getCaracteristicas().stream().map(c -> new CatalogoDto.Caracteristica(c.nombre(), c.valor())).toList());
  }

  private static String tipoImagen(byte[] b) {
    if (b.length > 12 && (b[0] & 0xFF) == 0xFF && (b[1] & 0xFF) == 0xD8 && (b[2] & 0xFF) == 0xFF) {
      return "image/jpeg";
    }
    if (b.length > 8 && (b[0] & 0xFF) == 0x89 && b[1] == 'P' && b[2] == 'N' && b[3] == 'G') {
      return "image/png";
    }
    if (b.length > 12 && b[0] == 'R' && b[1] == 'I' && b[2] == 'F' && b[3] == 'F'
        && b[8] == 'W' && b[9] == 'E' && b[10] == 'B' && b[11] == 'P') {
      return "image/webp";
    }
    return null;
  }
}
