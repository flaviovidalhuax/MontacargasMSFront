package com.montacargasms.auth;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
  Optional<Usuario> findByNombre(String nombre);
  Optional<Usuario> findByCorreo(String correo);
  boolean existsByNombre(String nombre);
  boolean existsByCorreo(String correo);
}
