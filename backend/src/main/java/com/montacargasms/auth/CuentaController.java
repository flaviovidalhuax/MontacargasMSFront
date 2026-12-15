package com.montacargasms.auth;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
class CuentaController {

  record RegistroRequest(
      @NotBlank @Size(min = 3, max = 60) @Pattern(regexp = "^[A-Za-z0-9._-]+$", message = "solo letras, números, punto, guion y guion bajo") String usuario,
      @NotBlank @Email @Size(max = 150) String correo,
      @NotBlank @Size(min = 10, max = 72, message = "debe tener entre 10 y 72 caracteres") String clave,
      @NotBlank @Size(max = 100) String codigo) {}

  record OlvideRequest(@NotBlank @Email @Size(max = 150) String correo) {}

  record RestablecerRequest(
      @NotBlank @Size(max = 100) String token,
      @NotBlank @Size(min = 10, max = 72, message = "debe tener entre 10 y 72 caracteres") String clave) {}

  private final CuentaService cuentas;
  private final JwtService jwt;

  CuentaController(CuentaService cuentas, JwtService jwt) {
    this.cuentas = cuentas;
    this.jwt = jwt;
  }

  @PostMapping("/registro")
  @ResponseStatus(HttpStatus.CREATED)
  AuthController.LoginResponse registro(@Valid @RequestBody RegistroRequest r, HttpServletRequest req) {
    Usuario u = cuentas.registrar(r.usuario(), r.correo(), r.clave(), r.codigo(), req.getRemoteAddr());
    return new AuthController.LoginResponse(jwt.emitir(u.getNombre(), u.getRol()), u.getNombre());
  }

  @PostMapping("/olvide")
  Map<String, String> olvide(@Valid @RequestBody OlvideRequest r, HttpServletRequest req) {
    cuentas.solicitarRecuperacion(r.correo(), req.getRemoteAddr());
    return Map.of("mensaje", "Si el correo está registrado, te enviamos un enlace para crear una contraseña nueva.");
  }

  @PostMapping("/restablecer")
  Map<String, String> restablecer(@Valid @RequestBody RestablecerRequest r) {
    cuentas.restablecer(r.token(), r.clave());
    return Map.of("mensaje", "Contraseña actualizada. Ya puedes entrar.");
  }
}
