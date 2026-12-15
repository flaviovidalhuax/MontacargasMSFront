package com.montacargasms.auth;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/auth")
class AuthController {

  record LoginRequest(@NotBlank @Size(max = 60) String usuario, @NotBlank @Size(max = 72) String clave) {}

  record LoginResponse(String token, String usuario) {}

  private final UsuarioRepository usuarios;
  private final PasswordEncoder encoder;
  private final JwtService jwt;
  private final LimitadorLogin limitador;

  AuthController(UsuarioRepository usuarios, PasswordEncoder encoder, JwtService jwt, LimitadorLogin limitador) {
    this.usuarios = usuarios;
    this.encoder = encoder;
    this.jwt = jwt;
    this.limitador = limitador;
  }

  @PostMapping("/login")
  LoginResponse login(@Valid @RequestBody LoginRequest r, HttpServletRequest req) {
    String clave = req.getRemoteAddr() + "|" + r.usuario().toLowerCase();
    limitador.verificar(clave);
    Usuario u = usuarios.findByNombre(r.usuario())
        .filter(x -> encoder.matches(r.clave(), x.getClaveHash()))
        .orElse(null);
    if (u == null) {
      limitador.fallo(clave);
      throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Usuario o contraseña incorrectos.");
    }
    limitador.exito(clave);
    return new LoginResponse(jwt.emitir(u.getNombre(), u.getRol()), u.getNombre());
  }
}
