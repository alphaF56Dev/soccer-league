# Soccer League Backend

API REST para la administración de una liga de futbol. El proyecto cubre el registro y la organización de personas, equipos, categorías, árbitros, jugadores, posiciones, torneos y campos de juego.

Este repositorio contiene el backend y los scripts del modelo de datos. Actualmente se encuentra en construcción.

## Funcionalidades

- Autenticación mediante JWT y protección de las rutas REST.
- Gestión de usuarios.
- Administración de miembros y tipos de miembro.
- Registro de jugadores y asignación de posiciones.
- Registro de equipos y asociación con categorías de liga.
- Administración de categorías de liga y categorías disponibles por miembro.
- Alta y baja de jugadores dentro de equipos y categorías.
- Administración de árbitros y asignación de categorías autorizadas.
- Administración geográfica: países, estados y municipios.
- Gestión de direcciones de los miembros.
- Registro de campos de juego.
- Asociación de campos con categorías y control de horarios, días y estado.
- Gestión de torneos y consulta de torneos activos por fecha.
- Acceso CORS preparado para un cliente Angular ejecutándose en `http://localhost:4200`.

## Arquitectura

El proyecto sigue una arquitectura por capas de Spring Boot:

```text
Cliente HTTP
    |
    v
Controllers / REST API
    |
    v
Services / lógica de aplicación
    |
    v
Repositories / Spring Data JPA
    |
    v
PostgreSQL
```

Las solicitudes pasan por los filtros de Spring Security y JWT antes de llegar a los controladores. Los controladores exponen recursos REST y delegan la lógica de negocio en servicios; los servicios utilizan repositorios JPA para consultar y modificar las entidades.

```text
src/main/java/com/alexfierro/league/
├── config/       Configuración de seguridad, CORS y JWT
├── controller/   Controladores REST
├── entity/       Entidades JPA y DTO
├── repository/   Repositorios Spring Data JPA
├── security/     Filtro y generación de tokens JWT
├── service/      Lógica de negocio
└── LeagueBackendApplication.java
```

## Tecnologías

- Java 17
- Spring Boot 3.5.5
- Spring Web
- Spring Data JPA / Hibernate
- Spring Security
- JWT con JJWT 0.11.5
- PostgreSQL
- Maven
- Apache Tomcat como servidor de aplicaciones o WAR desplegable

## Modelo de datos

El modelo principal relaciona:

- Personas o miembros con tipos de miembro y direcciones.
- Jugadores con miembros y posiciones.
- Equipos con miembros responsables y categorías de liga.
- Jugadores con equipos y categorías mediante registros de inscripción.
- Árbitros con miembros y categorías de liga.
- Canchas con municipios, categorías, horarios y días de juego.
- Torneos con categorías de liga y períodos de actividad.

Los scripts SQL disponibles están en `src/main/resources/DB/`:

- `BD_LIGA_b.sql`: esquema PostgreSQL vigente más completo.
- `BD_LIGA.sql`: versión adicional del esquema.
- `DB_Liga.xml`: modelo o definición exportada de la base de datos.
- `BD_LIGA.png`: diagrama de la base de datos.

## Requisitos

- JDK 17 o superior.
- PostgreSQL.
- Maven 3.8 o superior, aunque no es necesario instalarlo por separado porque se incluye Maven Wrapper.
- Un cliente REST como Postman, Insomnia o cURL.

## Configuración

1. Cree una base de datos PostgreSQL llamada `soccer_league`.
2. Ejecute el script `BD_LIGA_b.sql` para crear las tablas.
3. Configure la conexión en `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/soccer_league
spring.datasource.username=<usuario>
spring.datasource.password=<contraseña>
spring.datasource.driver-class-name=org.postgresql.Driver
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
```

Se recomienda reemplazar las credenciales configuradas por variables de entorno y eliminar cualquier secreto que ya haya sido versionado antes de publicar o desplegar el proyecto.

## Ejecución

En Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

La API estará disponible en `http://localhost:8080` por defecto.

Para compilar el proyecto:

```powershell
.\mvnw.cmd clean package
```

Para ejecutar las pruebas:

```powershell
.\mvnw.cmd test
```

## Autenticación

La aplicación expone autenticación en:

```text
POST /users/auth
```

Ejemplo de cuerpo:

```json
{
  "username": "usuario",
  "pw": "contraseña"
}
```

La respuesta contiene un token JWT. Debe enviarse en las solicitudes protegidas:

```text
Authorization: Bearer <token>
```

El token tiene una duración de una hora y el endpoint `/users/auth` es público. El resto de los endpoints requiere autenticación, excepto las opciones CORS.

## Recursos REST principales

| Recurso | Ruta base |
| --- | --- |
| Usuarios | `/users` |
| Miembros | `/member` |
| Tipos de miembro | `/member-type` |
| Jugadores | `/player` |
| Jugadores por equipo/categoría | `/player-category` |
| Equipos | `/team` |
| Equipos por categoría | `/team-category` |
| Categorías de liga | `/category-league` |
| Árbitros | `/referee` |
| Categorías de árbitros | `/category-referee` |
| Posiciones | `/position-catalog` |
| Países | `/countries` |
| Estados | `/state` |
| Municipios | `/municipality` |
| Direcciones | `/address` |
| Campos | `/field` |
| Categorías de campos | `/field-category` |
| Torneos | `/tournaments` |

Las operaciones disponibles incluyen consultas por identificador o filtros específicos, alta de registros y actualización o inactivación de entidades según el recurso.

## Estado actual

El backend cuenta con entidades y APIs REST para la administración principal de una liga. El esquema SQL también contempla partidos, tarjetas, goles, cambios y tiempos muertos, pero esas áreas pueden requerir controladores y servicios adicionales antes de estar disponibles como funcionalidades completas.