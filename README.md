# Sistema de Gestión de Prácticas Profesionales (`eva3_varas_brayan`)

**Autor:** Brayan Varas  
**Institución:** Instituto Profesional San Sebastián (IPSS)  
**Evaluación:** Unidad 3 — Desarrollo Backend con Java y Spring Boot  
**Tecnologías:** Java, Spring Boot, Spring Data JPA, PostgreSQL, Jakarta Validation, Lombok, Maven.

---

## 1. Introducción

El presente proyecto implementa una API RESTful desarrollada en **Java** con el framework **Spring Boot**, diseñada para resolver la problemática de gestión, registro y seguimiento de prácticas profesionales de estudiantes egresados de un colegio técnico profesional.

La solución centraliza de forma íntegra y segura la información de **estudiantes, profesores supervisores, empresas y jefes directos**, aplicando herencia orientada a objetos, validaciones en tiempo real, auditoría automática de registros y control de operaciones CRUD diferenciado según el perfil de usuario.

---

## 2. Análisis y Selección del Sistema Gestor de Base de Datos (SGBD)

Para garantizar la persistencia óptima en Spring Boot, se compararon motores de bases de datos relacionales y no relacionales según las necesidades del dominio:

| Criterio | PostgreSQL (Seleccionado) | MySQL | MongoDB |
| :--- | :--- | :--- | :--- |
| **Modelo de Datos** | Relacional robusto con soporte nativo para esquemas, claves foráneas y herencia (`JOINED`). | Relacional estructurado mediante tablas y claves foráneas. | No relacional orientado a documentos JSON/BSON sin esquema fijo. |
| **Transacciones e Integridad** | Cumplimiento estricto **ACID**, ideal para operaciones transaccionales (`@Transactional`). | Cumplimiento ACID mediante motor InnoDB. | Transacciones multi-documento con mayor costo de rendimiento. |
| **Idoneidad para el Proyecto** | **Óptimo:** Asegura consistencia referencial entre Estudiante, Práctica, Empresa y Supervisor. | Adecuado, aunque con menor flexibilidad en tipos de datos avanzados. | **Complementario:** Útil únicamente para bitácoras o registros no estructurados. |

### Justificación y Optimización
Se seleccionó **PostgreSQL** (`eva3_varas_brayan`) debido a las fuertes relaciones entre las entidades del sistema y la necesidad de integridad referencial estricta. Asimismo, en `application.properties` se configuró el pool de conexiones **HikariCP** (`maximum-pool-size=10`, `minimum-idle=5`, `connection-timeout=20000`) para optimizar el rendimiento y la seguridad en el acceso concurrente a los datos.

---

## 3. Arquitectura del Proyecto

El sistema sigue una arquitectura multicapa desacoplada bajo el paquete base `cl.ipss.eva3_varas_brayan`:

```text
src/main/java/cl/ipss/eva3_varas_brayan/
├── Eva3VarasBrayanApplication.java        # Clase principal con @EnableJpaAuditing
├── config/
│   └── JpaAuditingConfig.java             # Configuración global de auditoría JPA
├── model/
│   ├── Auditable.java                     # Superclase con fechas automáticas de creación/edición
│   ├── Persona.java                       # Entidad padre con estrategia InheritanceType.JOINED
│   ├── Estudiante.java                    # Subclase de Persona (carrera, año de egreso)
│   ├── Profesor.java                      # Subclase de Persona (especialidad)
│   ├── JefeDirecto.java                   # Subclase de Persona (cargo)
│   ├── Empresa.java                       # Entidad de empresa receptora
│   └── PracticaProfesional.java           # Entidad central transaccional
├── repository/
│   ├── EstudianteRepository.java
│   ├── ProfesorRepository.java
│   ├── EmpresaRepository.java
│   ├── JefeDirectoRepository.java
│   └── PracticaRepository.java            # Incluye consulta derivada findByEstudianteId
├── service/
│   └── PracticaService.java               # Lógica de negocio y control @Transactional
└── controller/
    ├── EstudiantePracticaController.java  # Endpoints limitados para Estudiantes (POST, GET)
    └── ProfesorPracticaController.java    # Endpoints CRUD completos para Profesores
```

---

## 4. Modelo de Datos, Herencia, Validaciones y Auditoría

* **Herencia Relacional (`InheritanceType.JOINED`):** La clase abstracta `Persona` centraliza los datos comunes (`rut`, `nombreCompleto`, `email`, `telefono`) evitando duplicidad en la base de datos. Las entidades `Estudiante`, `Profesor` y `JefeDirecto` heredan de ella mediante `@PrimaryKeyJoinColumn(name = "persona_id")`.
* **Auditoría en Tiempo Real:** La superclase `@MappedSuperclass` `Auditable` utiliza `@CreatedDate`, `@LastModifiedDate`, `@PrePersist` y `@PreUpdate` para registrar automáticamente `fecha_creacion` y `fecha_actualizacion` en todas las tablas.
* **Validación de Integridad:** Se emplean anotaciones de *Jakarta Bean Validation* (`@Valid`, `@NotBlank`, `@Email`, `@NotNull`) tanto en las entidades raíz como en las relaciones anidadas, además de restricciones SQL (`nullable = false`, `unique = true`), bloqueando datos incompletos o con formato incorrecto antes de llegar a la base de datos.
* **Transaccionalidad:** La capa `PracticaService` utiliza `@Transactional` en todas las operaciones de escritura (`registrarPractica`, `actualizarPractica`, `eliminarPractica`) y validación de reglas de negocio (como verificar que la fecha de término no sea anterior a la de inicio), asegurando *rollback* automático ante cualquier fallo.

---

## 5. Endpoints de la API REST (Control por Perfil)

### Perfil Estudiante (`/api/estudiantes/practicas`)

| Método | Endpoint | Descripción | Código Éxito |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/estudiantes/practicas` | Registra una nueva práctica profesional junto con sus entidades vinculadas. | `201 Created` |
| `GET` | `/api/estudiantes/practicas/estudiante/{id}` | Lista únicamente las prácticas asociadas al ID del estudiante consultado. | `200 OK` |

### Perfil Profesor Supervisor (`/api/profesores/practicas`)

| Método | Endpoint | Descripción | Código Éxito |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/profesores/practicas` | Crea un nuevo registro de práctica profesional. | `201 Created` |
| `GET` | `/api/profesores/practicas` | Obtiene el listado completo de todas las prácticas registradas. | `200 OK` |
| `GET` | `/api/profesores/practicas/{id}` | Consulta el detalle de una práctica específica por su ID. | `200 OK` |
| `PUT` | `/api/profesores/practicas/{id}` | Actualiza los datos y estado (ej. `EN_CURSO` a `FINALIZADA`) de una práctica. | `200 OK` |
| `DELETE` | `/api/profesores/practicas/{id}` | Elimina un registro de práctica profesional del sistema. | `204 No Content` |

---

## 6. Guía de Instalación y Ejecución

1. **Base de Datos:** Crear una base de datos vacía en PostgreSQL (mediante **DBeaver** o consola `psql`) llamada:
   ```sql
   CREATE DATABASE eva3_varas_brayan;
   ```
2. **Configuración:** Verificar las credenciales de PostgreSQL en `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/eva3_varas_brayan
   spring.datasource.username=postgres
   spring.datasource.password=tu_password
   spring.jpa.hibernate.ddl-auto=update
   ```
3. **Ejecución:** Abrir una terminal en la raíz del proyecto y ejecutar el wrapper de Maven:
   * **Windows:**
     ```cmd
     .\mvnw.cmd spring-boot:run
     ```
   * **Linux / macOS:**
     ```bash
     ./mvnw spring-boot:run
     ```
4. El servidor iniciará en `http://localhost:8080` y Hibernate generará automáticamente las 6 tablas (`personas`, `estudiantes`, `profesores`, `jefes_directos`, `empresas`, `practicas_profesionales`).

---

## 7. Pruebas Funcionales Realizadas

Las pruebas de integración se ejecutaron con **Postman** y se verificaron directamente sobre PostgreSQL mediante **DBeaver**:

1. **Creación de Práctica (`POST /api/estudiantes/practicas`):** Persistencia exitosa en cascada de estudiante, profesor, empresa y jefe directo, generando marcas de auditoría en tiempo real (`201 Created`).
2. **Consulta por Estudiante (`GET /api/estudiantes/practicas/estudiante/1`):** Filtrado efectivo de registros propios del alumno (`200 OK`).
3. **Supervisión y Edición por Profesor (`GET` y `PUT /api/profesores/practicas/1`):** Actualización de estado a `FINALIZADA` y refresco automático de `fecha_actualizacion` (`200 OK`).
4. **Eliminación por Profesor (`DELETE /api/profesores/practicas/1`):** Baja controlada del registro respetando la integridad referencial (`204 No Content`).
5. **Validación de Datos en Tiempo Real (`POST` con datos inválidos):** Al enviar campos obligatorios vacíos (`rut`) o correos sin formato válido (`email`), el sistema rechazó la petición devolviendo **`400 Bad Request`**, protegiendo la integridad de la base de datos.

---

## 8. Conclusiones

La implementación del sistema backend con **Java, Spring Boot y PostgreSQL** cumple satisfactoriamente con los requerimientos operativos para la gestión de prácticas profesionales. La aplicación de herencia `JOINED` eliminó la redundancia de datos entre los distintos actores del sistema, mientras que las validaciones con *Jakarta Validation*, la auditoría automática (`@EnableJpaAuditing`) y la gestión transaccional (`@Transactional`) garantizaron la consistencia, seguridad y trazabilidad de cada operación CRUD diferenciada por perfil.

https://github.com/b-varas/eva3_varas_brayan_web2.git
