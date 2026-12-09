package com.montacargasms.auth;

import java.time.Instant;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TokenRecuperacionRepository extends JpaRepository<TokenRecuperacion, Long> {
  Optional<TokenRecuperacion> findByTokenHash(String tokenHash);
  void deleteByUsuarioId(Long usuarioId);
  void deleteByExpiraEnBefore(Instant limite);
}
