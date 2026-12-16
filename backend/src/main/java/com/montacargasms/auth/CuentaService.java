package com.montacargasms.auth;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Duration;
import java.time.Instant;
import java.util.Base64;
import java.util.HexFormat;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
class CuentaService {
  private static final Logger log = LoggerFactory.getLogger(CuentaService.class);
  private static final Duration VIGENCIA_TOKEN = Duration.ofMinutes(30);
  private static final SecureRandom ALEATORIO = new SecureRandom();

  private final UsuarioRepository usuarios;
  private final TokenRecuperacionRepository tokens;
  private final PasswordEncoder encoder;
  private final LimitadorLogin limitador;
  private final ObjectProvider<JavaMailSender> correo;
  private final String codigoRegistro;
  private final String urlBase;
  private final String remitente;
  private final boolean mostrarEnlace;

  CuentaService(UsuarioRepository usuarios, TokenRecuperacionRepository tokens, PasswordEncoder encoder,
      LimitadorLogin limitador, ObjectProvider<JavaMailSender> correo,
      @Value("${app.registro.codigo}") String codigoRegistro,
      @Value("${app.recuperacion.url-base}") String urlBase,
      @Value("${app.recuperacion.remitente}") String remitente,
      @Value("${app.recuperacion.mostrar-enlace-en-log}") boolean mostrarEnlace) {
    this.usuarios = usuarios;
    this.tokens = tokens;
    this.encoder = encoder;
    this.limitador = limitador;
    this.correo = correo;
    this.codigoRegistro = codigoRegistro.trim();
    if (this.codigoRegistro.isEmpty()) {
      log.warn("CODIGO_REGISTRO está vacío: nadie podrá crear cuentas de administrador por registro (las cuentas sin código siguen siendo usuarios normales).");
    } else {
      log.info("Código de administrador configurado ({} caracteres). Cuentas sin código: usuario normal.", this.codigoRegistro.length());
    }
    this.urlBase = urlBase.endsWith("/") ? urlBase.substring(0, urlBase.length() - 1) : urlBase;
    this.remitente = remitente;
    this.mostrarEnlace = mostrarEnlace;
  }

  @Transactional
  Usuario registrar(String nombre, String correoUsuario, String clave, String codigo, String ip) {
    // Sin código se crea un usuario normal; con el código correcto, un administrador.
    String rol = "USUARIO";
    String intento = codigo == null ? "" : codigo.trim();
    if (!intento.isEmpty()) {
      if (codigoRegistro.isBlank()) {
        throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No hay código de administrador configurado en el servidor.");
      }
      String llave = "registro|" + ip;
      limitador.verificar(llave);
      if (!MessageDigest.isEqual(intento.getBytes(StandardCharsets.UTF_8), codigoRegistro.getBytes(StandardCharsets.UTF_8))) {
        limitador.fallo(llave);
        throw new ResponseStatusException(HttpStatus.FORBIDDEN, "El código no es correcto. Si no eres administrador, déjalo vacío.");
      }
      rol = "ADMIN";
    }
    validarClave(clave);
    String mail = correoUsuario.trim().toLowerCase();
    if (usuarios.existsByNombre(nombre.trim())) {
      throw new ResponseStatusException(HttpStatus.CONFLICT, "Ese usuario ya existe.");
    }
    if (usuarios.existsByCorreo(mail)) {
      throw new ResponseStatusException(HttpStatus.CONFLICT, "Ese correo ya está registrado.");
    }
    try {
      return usuarios.saveAndFlush(new Usuario(nombre.trim(), mail, encoder.encode(clave), rol));
    } catch (DataIntegrityViolationException e) {
      throw new ResponseStatusException(HttpStatus.CONFLICT, "Ese usuario o correo ya existe.");
    }
  }

  /** Responde igual exista o no el correo, para no revelar quién tiene cuenta. */
  @Transactional
  void solicitarRecuperacion(String correoUsuario, String ip) {
    String llave = "olvide|" + ip;
    limitador.verificar(llave);
    limitador.fallo(llave); // cada solicitud cuenta: máximo 5 cada 15 minutos por IP
    tokens.deleteByExpiraEnBefore(Instant.now());
    usuarios.findByCorreo(correoUsuario.trim().toLowerCase()).ifPresent(u -> {
      tokens.deleteByUsuarioId(u.getId());
      byte[] bytes = new byte[32];
      ALEATORIO.nextBytes(bytes);
      String token = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
      tokens.save(new TokenRecuperacion(u.getId(), hash(token), Instant.now().plus(VIGENCIA_TOKEN)));
      enviar(u, urlBase + "/restablecer?token=" + token);
    });
  }

  @Transactional
  void restablecer(String token, String clave) {
    validarClave(clave);
    ResponseStatusException invalido =
        new ResponseStatusException(HttpStatus.BAD_REQUEST, "El enlace no es válido o ya venció.");
    TokenRecuperacion t = tokens.findByTokenHash(hash(token))
        .filter(x -> x.getExpiraEn().isAfter(Instant.now()))
        .orElseThrow(() -> invalido);
    Usuario u = usuarios.findById(t.getUsuarioId()).orElseThrow(() -> invalido);
    u.setClaveHash(encoder.encode(clave));
    tokens.deleteByUsuarioId(u.getId());
  }

  private static void validarClave(String clave) {
    if (clave.getBytes(StandardCharsets.UTF_8).length > 72) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La contraseña es demasiado larga.");
    }
  }

  private static String hash(String token) {
    try {
      return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(token.getBytes(StandardCharsets.UTF_8)));
    } catch (NoSuchAlgorithmException e) {
      throw new IllegalStateException(e);
    }
  }

  private void enviar(Usuario u, String enlace) {
    JavaMailSender sender = correo.getIfAvailable();
    if (sender == null) {
      log.warn("SMTP no configurado: no se envió el correo de recuperación.");
      if (mostrarEnlace) log.info("Enlace de recuperación para {}: {}", u.getNombre(), enlace);
      return;
    }
    try {
      SimpleMailMessage m = new SimpleMailMessage();
      if (!remitente.isBlank()) m.setFrom(remitente);
      m.setTo(u.getCorreo());
      m.setSubject("Recupera tu contraseña - Montacargas MS");
      m.setText("Hola " + u.getNombre() + ",\n\nPara crear una contraseña nueva abre este enlace (vale 30 minutos):\n"
          + enlace + "\n\nSi no lo pediste, ignora este mensaje.");
      sender.send(m);
    } catch (MailException e) {
      log.error("No se pudo enviar el correo de recuperación", e);
    }
  }
}
