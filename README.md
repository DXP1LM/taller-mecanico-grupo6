# Sistema para Taller Mecánico - Grupo 6

**Curso:** Proyecto de Ingeniería de Software — UNSA  
**Integrantes:**
- Jhordan Alexander Quispe Ancco (Product Owner)
- Diego Alexander Luque Mamani (Scrum Master)

## Estructura del repositorio

- `/backend`: API REST en Java 17 + Spring Boot + Spring Security (JWT) + MySQL.
- `/frontend`: Aplicación Angular (inicio en Sprint 2).
- `/docker`: Configuración de contenedores (entrega final).
- `/docs`: Documentación del proyecto, colección de Postman y capturas de pruebas (`200`, `401`, `403`).

## Requisitos locales

- Java 17+ (el proyecto usa Maven Wrapper `mvnw.cmd` / `./mvnw`)
- MySQL Server 8.0 y MySQL Workbench
- Postman o Insomnia (para pruebas de API)

## Configuración de variables de entorno

El repositorio no incluye contraseñas ni claves secretas. Define estas variables antes de iniciar el backend (ver `backend/.env.example`):

| Variable | Descripción | Valor por defecto |
| :--- | :--- | :--- |
| `DB_URL` | URL JDBC de MySQL | `jdbc:mysql://localhost:3306/taller` |
| `DB_USERNAME` | Usuario de MySQL | *(obligatorio)* |
| `DB_PASSWORD` | Contraseña de MySQL | *(obligatorio)* |
| `SERVER_PORT` | Puerto HTTP del backend | `8080` |
| `JWT_SECRET` | Clave secreta HMAC-SHA256 (mín. 32 caracteres) | *(obligatorio)* |
| `JWT_MINUTES` | Minutos de vigencia del token JWT | `30` |

## Base de datos y datos de prueba (Sprint 1)

1. En MySQL Workbench, crear la base de datos:
   ```sql
   CREATE DATABASE IF NOT EXISTS taller;
   ```
2. Ejecutar el backend una primera vez para que Hibernate cree las tablas (`ddl-auto=update`).
3. Ejecutar el script `datos_iniciales_semana4.sql` entregado por el docente sobre la base `taller` para cargar los roles (`ADMINISTRADOR`, `RECEPCIONISTA`, `MECANICO`) y usuarios de prueba.

## Ejecutar el backend (PowerShell)

```powershell
cd backend
$env:DB_USERNAME="root"
$env:DB_PASSWORD="tu_password"
$env:JWT_SECRET="una_clave_secreta_de_al_menos_32_caracteres"
.\mvnw.cmd spring-boot:run
```

## Flujo de trabajo Git

- Ramas principales: `main` (estable) y `develop` (integración).
- Cada historia o módulo se trabaja en una rama `feature/...` y se integra a `develop` mediante Pull Request revisado por el otro integrante.
