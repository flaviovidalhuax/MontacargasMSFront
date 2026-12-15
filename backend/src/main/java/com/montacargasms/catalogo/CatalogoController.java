package com.montacargasms.catalogo;

import com.montacargasms.catalogo.CatalogoDto.Card;
import com.montacargasms.catalogo.CatalogoDto.Solicitud;
import jakarta.validation.Valid;
import java.time.Duration;
import java.util.List;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/** Listar y ver fotos es público (es el catálogo del sitio); agregar y eliminar pide sesión. */
@RestController
@RequestMapping("/api/catalogo")
class CatalogoController {

  private final CatalogoService catalogo;

  CatalogoController(CatalogoService catalogo) {
    this.catalogo = catalogo;
  }

  @GetMapping
  List<Card> listar(@RequestParam(required = false) String tipo) {
    return catalogo.listar(tipo);
  }

  @GetMapping("/{id}/foto")
  ResponseEntity<byte[]> foto(@PathVariable Long id) {
    CatalogoFoto f = catalogo.foto(id);
    return ResponseEntity.ok()
        .contentType(MediaType.parseMediaType(f.getTipo()))
        .cacheControl(CacheControl.maxAge(Duration.ofDays(1)).cachePublic())
        .body(f.getDatos());
  }

  @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
  @ResponseStatus(HttpStatus.CREATED)
  Card crear(@RequestPart("datos") @Valid Solicitud datos, @RequestPart("foto") MultipartFile foto,
      @AuthenticationPrincipal Jwt jwt) {
    return catalogo.crear(datos, foto, jwt.getSubject());
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  void borrar(@PathVariable Long id) {
    catalogo.borrar(id);
  }
}
