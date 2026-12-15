package com.montacargasms.config;

import com.montacargasms.auth.Usuario;
import com.montacargasms.auth.UsuarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/** Crea el primer usuario si la tabla está vacía y ADMIN_USUARIO / ADMIN_CLAVE están definidos. */
@Component
class AdminInicial implements CommandLineRunner {
  private static final Logger log = LoggerFactory.getLogger(AdminInicial.class);

  private final UsuarioRepository usuarios;
  private final PasswordEncoder encoder;
  private final String nombre;
  private final String clave;
  private final String correo;

  AdminInicial(UsuarioRepository usuarios, PasswordEncoder encoder,
      @Value("${app.admin.usuario}") String nombre, @Value("${app.admin.clave}") String clave, @Value("${app.admin.correo}") String correo) {
    this.usuarios = usuarios;
    this.encoder = encoder;
    this.nombre = nombre;
    this.clave = clave;
    this.correo = correo.isBlank() ? null : correo.trim().toLowerCase();
  }

  @Override
  public void run(String... args) {
    if (usuarios.count() > 0) return;
    if (nombre.isBlank() || clave.length() < 10) {
      log.warn("No hay usuarios. Define ADMIN_USUARIO y ADMIN_CLAVE (mínimo 10 caracteres) para crear el primero.");
      return;
    }
    usuarios.save(new Usuario(nombre.trim(), correo, encoder.encode(clave), "ADMIN"));
    log.info("Usuario inicial '{}' creado.", nombre.trim());
  }
}
