# Sistema para Taller Mecánico - AutoTaller

**Curso**: Proyecto de Ingeniería de Software  
**Institución**: Universidad Nacional de San Agustín de Arequipa (UNSA)  
**Grupo**: Grupo 6  

### Integrantes
* **Diego Alexander Luque Mamani** - Product Owner / Desarrollador
* **Jhordan Alexander Quispe Ancco** - Scrum Master / Desarrollador

---

## 📁 Estructura del Repositorio

* `/backend`: Aplicación Backend desarrollada en Java 17+ con Spring Boot, Spring Security y JWT.
* `/frontend`: Aplicación Frontend en Angular con TypeScript, rutas protegidas y diseño responsivo.
* `/docker`: Archivos de orquestación `docker-compose.yml` y variables de entorno para MySQL, Backend y Frontend.
* `/docs`: Documentación oficial de Ingeniería de Software para entregas y sustentación:
  * [01_Documento_de_Requerimientos.md](file:///C:/Users/DLM/Desktop/proyectos-de-sftwr/docs/01_Documento_de_Requerimientos.md): Requerimientos funcionales, no funcionales y reglas de negocio según la plantilla oficial.
  * [02_Product_Backlog.md](file:///C:/Users/DLM/Desktop/proyectos-de-sftwr/docs/02_Product_Backlog.md): Historias de usuario completas con criterios de aceptación y priorización MoSCoW.
  * [03_DER_y_Casos_de_Uso.md](file:///C:/Users/DLM/Desktop/proyectos-de-sftwr/docs/03_DER_y_Casos_de_Uso.md): Modelo entidad-relación (15 tablas para MySQL) y diagrama de casos de uso por roles.
  * [04_Diagramas_de_Secuencia.md](file:///C:/Users/DLM/Desktop/proyectos-de-sftwr/docs/04_Diagramas_de_Secuencia.md): Procesos transaccionales clave (cotización con regla del 10%, cobros/cierre de caja, compras y kardex).

---

## 🛠️ Tecnologías Empleadas

* **Base de Datos**: MySQL 8.0
* **Backend**: Java 17+, Spring Boot 3+, Spring Data JPA, Spring Security, JWT (HMAC-SHA256)
* **Frontend**: Angular 17+, Bootstrap / TailwindCSS, Chart.js
* **Contenedores**: Docker y Docker Compose
* **Control de Versiones**: Git con flujo GitFlow (`main`, `develop`, `feature/*`)
