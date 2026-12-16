# API de Montacargas MS (Spring Boot + MySQL)

Java 21, Spring Boot 3.3, MySQL 8. El esquema lo crea Flyway al arrancar.

## 1. Base de datos
```sql
CREATE DATABASE montacargas CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE USER 'ms_api'@'localhost' IDENTIFIED BY 'cambia-esta-clave';
GRANT ALL ON montacargas.* TO 'ms_api'@'localhost';
```

## 2. Variables de entorno
| Variable | Uso |
|---|---|
| `DB_USUARIO`, `DB_CLAVE` | Usuario de MySQL (obligatorias) |
| `DB_URL` | Opcional. Por defecto `jdbc:mysql://localhost:3306/montacargas` |
| `JWT_SECRET` | Obligatoria, mínimo 32 caracteres aleatorios |
| `ADMIN_USUARIO`, `ADMIN_CLAVE` | Crean el primer usuario si no hay ninguno (clave de 10+ caracteres) |
| `ADMIN_CORREO` | Opcional: correo del primer usuario, para recuperar su contraseña |
| `CODIGO_REGISTRO` | Código de administrador: quien lo escribe al crear su cuenta queda como `ADMIN`. Vacío = nadie puede hacerse administrador al registrarse |
| `APP_URL` | Dirección pública del sitio (para el enlace del correo). Por defecto `http://localhost:3000` |
| `SPRING_MAIL_HOST`, `SPRING_MAIL_PORT`, `SPRING_MAIL_USERNAME`, `SPRING_MAIL_PASSWORD` | Servidor SMTP para enviar el correo de recuperación |
| `MAIL_REMITENTE` | Correo "de" (normalmente igual al usuario SMTP) |
| `CORS_ORIGINS` | Dominios del frontend separados por coma. Por defecto `http://localhost:3000` |

## 3. Arrancar
```
cd backend
mvn spring-boot:run
```

## Endpoints
- `POST /api/auth/login` `{usuario, clave}` devuelve `{token, usuario}` (JWT de 8 horas)
- `POST /api/auth/registro` `{usuario, correo, clave, codigo?}` crea la cuenta y devuelve el token (`codigo` vacío = usuario normal; correcto = administrador)
- `POST /api/auth/olvide` `{correo}` envía el enlace de recuperación (responde igual exista o no el correo)
- `POST /api/auth/restablecer` `{token, clave}` cambia la contraseña (el enlace vale 30 minutos y es de un solo uso)
- `GET /api/catalogo` lista las cards del catálogo (público); `GET /api/catalogo/{id}/foto` devuelve su foto (público)
- `POST /api/catalogo` (multipart: `datos` JSON + `foto` JPG/PNG/WEBP de hasta 5 MB) y `DELETE /api/catalogo/{id}` requieren sesión
- `POST /api/ordenes` crea una orden con su firma (requiere `Authorization: Bearer <token>`)
- `GET /api/ordenes?q=1678` busca por número de orden (parcial) o nombre de cliente; sin `q` devuelve las 100 más recientes
- `GET /api/ordenes/{id}` orden completa con firma
- `GET /api/ordenes/{id}/pdf` descarga la orden como archivo PDF (la genera el servidor con OpenPDF)
- `PUT /api/ordenes/{id}` corrige una orden guardada

## Notas de seguridad
- Usa HTTPS en producción (el token y los datos viajan por la red).
- La clave se guarda con BCrypt. Hay límite de 5 intentos fallidos por IP y usuario cada 15 minutos (en memoria).
- Para más usuarios, inserta filas en `usuario` con una clave BCrypt, o amplía el proyecto con un endpoint de alta.

## Roles

- `ADMIN`: además de las órdenes de servicio, agrega y elimina los equipos de venta y renta (página Catálogo).
- `USUARIO`: solo órdenes de servicio. Toda cuenta creada sin código es `USUARIO`; con el código correcto es `ADMIN` (un código incorrecto no crea la cuenta).
- El primer usuario (`ADMIN_USUARIO`) es `ADMIN`. Al actualizar, la migración V6 vuelve `ADMIN` al usuario más antiguo y los demás quedan como `USUARIO`.
- El rol va dentro del token. Si cambias un rol, esa persona debe salir y volver a entrar para que se aplique.
- Para hacer administrador a alguien: `UPDATE usuario SET rol = 'ADMIN' WHERE nombre = 'su_usuario';`
- Para quitarlo: `UPDATE usuario SET rol = 'USUARIO' WHERE nombre = 'su_usuario';` (el token anterior sigue valiendo hasta 8 horas).
- Lo exige el servidor: aunque alguien escriba `/catalogo` en la barra, `POST` y `DELETE /api/catalogo` responden 403 sin rol `ADMIN`. Ver el catálogo (`GET`) sigue siendo público.

## Recuperación de contraseña
Se envía un correo con un enlace de un solo uso (30 minutos). Sin SMTP configurado, el correo no sale.
Para pruebas locales puedes poner `app.recuperacion.mostrar-enlace-en-log: true` y copiar el enlace de la consola;
no lo dejes activo en producción.
Si tu usuario inicial se creó antes de esta versión no tiene correo; asígnalo con:
```sql
UPDATE usuario SET correo = 'tu@correo.com' WHERE nombre = 'tu_usuario';
```
Cambiar la contraseña no cierra las sesiones ya abiertas: su token sigue válido hasta que vence (8 horas).
