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
| `CORS_ORIGINS` | Dominios del frontend separados por coma. Por defecto `http://localhost:3000` |

## 3. Arrancar
```
cd backend
mvn spring-boot:run
```

## Endpoints
- `POST /api/auth/login` `{usuario, clave}` devuelve `{token, usuario}` (JWT de 8 horas)
- `POST /api/ordenes` crea una orden con su firma (requiere `Authorization: Bearer <token>`)
- `GET /api/ordenes` últimas 100 órdenes
- `GET /api/ordenes/{id}` orden completa con firma

## Notas de seguridad
- Usa HTTPS en producción (el token y los datos viajan por la red).
- La clave se guarda con BCrypt. Hay límite de 5 intentos fallidos por IP y usuario cada 15 minutos (en memoria).
- Para más usuarios, inserta filas en `usuario` con una clave BCrypt, o amplía el proyecto con un endpoint de alta.
