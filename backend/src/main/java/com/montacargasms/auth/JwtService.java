package com.montacargasms.auth;

import java.time.Duration;
import java.time.Instant;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

@Service
class JwtService {
  private static final Duration VIGENCIA = Duration.ofHours(8);

  private final JwtEncoder encoder;

  JwtService(JwtEncoder encoder) {
    this.encoder = encoder;
  }

  String emitir(String usuario, String rol) {
    Instant ahora = Instant.now();
    JwtClaimsSet claims = JwtClaimsSet.builder()
        .subject(usuario)
        .claim("rol", rol)
        .issuedAt(ahora)
        .expiresAt(ahora.plus(VIGENCIA))
        .build();
    return encoder.encode(JwtEncoderParameters.from(JwsHeader.with(MacAlgorithm.HS256).build(), claims)).getTokenValue();
  }
}
