# Soccer League Backend

[English](#english) | [Español](#español)

## English

REST API for administering a soccer league. The project covers the registration and organization of people, teams, categories, referees, players, positions, tournaments, and playing fields.

This repository contains the backend and database model scripts. The project is currently under construction.

### Features

- JWT authentication and REST route protection.
- User management.
- Member and member-type management.
- Player registration and position assignment.
- Team registration and association with league categories.
- League-category and member-category administration.
- Player enrollment and removal within teams and categories.
- Referee administration and assignment of authorized categories.
- Geographic management for countries, states, and municipalities.
- Member address management.
- Playing-field registration.
- Field-category association and schedule, day, and status management.
- Tournament management and active-tournament queries by date.
- CORS configured for an Angular client running at `http://localhost:4200`.

### Architecture

The project uses a layered Spring Boot architecture:

```text
HTTP client
    |
    v
Controllers / REST API
    |
    v
Services / application logic
    |
    v
Repositories / Spring Data JPA
    |
    v
PostgreSQL
```

Requests pass through Spring Security and JWT filters before reaching the controllers. Controllers expose REST resources and delegate business logic to services; services use JPA repositories to query and update entities.

```text
src/main/java/com/alexfierro/league/
├── config/       Security, CORS, and JWT configuration
├── controller/   REST controllers
├── entity/       JPA entities and DTOs
├── repository/   Spring Data JPA repositories
├── security/     JWT filter and token generation
├── service/      Business logic
└── LeagueBackendApplication.java
```

### Technologies

- Java 17
- Spring Boot 3.5.5
- Spring Web
- Spring Data JPA / Hibernate
- Spring Security
- JJWT 0.11.5
- PostgreSQL
- Maven
- Apache Tomcat or deployable WAR

### Data model

The main model relates:

- People or members to member types and addresses.
- Players to members and positions.
- Teams to responsible members and league categories.
- Players to teams and categories through enrollment records.
- Referees to members and league categories.
- Fields to municipalities, categories, schedules, and game days.
- Tournaments to league categories and activity periods.

SQL scripts are available in `src/main/resources/DB/`:

- `BD_LIGA_b.sql`: most complete current PostgreSQL schema.
- `BD_LIGA.sql`: additional schema version.
- `DB_Liga.xml`: exported database model or definition.
- `BD_LIGA.png`: database diagram.

### Requirements

- JDK 17 or later.
- PostgreSQL.
- Maven 3.8 or later. Maven is also optional because the Maven Wrapper is included.
- A REST client such as Postman, Insomnia, or cURL.

### Configuration

1. Create a PostgreSQL database named `soccer_league`.
2. Run `BD_LIGA_b.sql` to create the tables.
3. Configure the connection in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/soccer_league
spring.datasource.username=<username>
spring.datasource.password=<password>
spring.datasource.driver-class-name=org.postgresql.Driver
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.hibernate.naming.physical-strategy=org.hibernate.boot.model.naming.PhysicalNamingStrategyStandardImpl
```

Use environment variables or an external secrets manager for credentials in deployed environments. Do not commit database passwords or other secrets.

### Running the application

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

The API is available at `http://localhost:8080` by default.

Build the project:

```powershell
.\mvnw.cmd clean package
```

Run the tests:

```powershell
.\mvnw.cmd test
```

### Authentication

Authentication is exposed at:

```text
POST /users/auth
```

Example request body:

```json
{
  "username": "user",
  "pw": "password"
}
```

The response contains a JWT token. Send it in protected requests:

```text
Authorization: Bearer <token>
```

The token is valid for one hour. `/users/auth` is public; all other endpoints require authentication.

### Main REST resources

| Resource | Base route |
| --- | --- |
| Users | `/users` |
| Members | `/member` |
| Member types | `/member-type` |
| Players | `/player` |
| Players by team/category | `/player-category` |
| Teams | `/team` |
| Teams by category | `/team-category` |
| League categories | `/category-league` |
| Referees | `/referee` |
| Referee categories | `/category-referee` |
| Positions | `/position-catalog` |
| Countries | `/countries` |
| States | `/state` |
| Municipalities | `/municipality` |
| Addresses | `/address` |
| Fields | `/field` |
| Field categories | `/field-category` |
| Tournaments | `/tournaments` |

Available operations include queries by identifier or specific filters, record creation, and entity updates or status changes depending on the resource.

### Current status

The backend contains entities and REST APIs for core league administration. The SQL schema also includes matches, cards, goals, substitutions, and timeouts, but those areas may require additional controllers and services before they are fully available.

---

## Español

API REST para la administración de una liga de fútbol. El proyecto cubre el registro y la organización de personas, equipos, categorías, árbitros, jugadores, posiciones, torneos y campos de juego.

Este repositorio contiene el backend y los scripts del modelo de datos. Actualmente el proyecto se encuentra en construcción.

### Funcionalidades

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

### Arquitectura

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

### Tecnologías

- Java 17
- Spring Boot 3.5.5
- Spring Web
- Spring Data JPA / Hibernate
- Spring Security
- JWT con JJWT 0.11.5
- PostgreSQL
- Maven
- Apache Tomcat como servidor de aplicaciones o WAR desplegable

### Modelo de datos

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

### Requisitos

- JDK 17 o superior.
- PostgreSQL.
- Maven 3.8 o superior, aunque no es necesario instalarlo por separado porque se incluye Maven Wrapper.
- Un cliente REST como Postman, Insomnia o cURL.

### Configuración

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
spring.jpa.hibernate.naming.physical-strategy=org.hibernate.boot.model.naming.PhysicalNamingStrategyStandardImpl
```

Use variables de entorno o un gestor externo de secretos para las credenciales en entornos desplegados. No confirme contraseñas de base de datos ni otros secretos.

### Ejecución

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

### Autenticación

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

El token tiene una duración de una hora. El endpoint `/users/auth` es público y el resto de los endpoints requiere autenticación.

### Recursos REST principales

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

Las operaciones disponibles incluyen consultas por identificador o filtros específicos, alta de registros y actualización o cambio de estado de las entidades según el recurso.

### Estado actual

El backend cuenta con entidades y APIs REST para la administración principal de una liga. El esquema SQL también contempla partidos, tarjetas, goles, cambios y tiempos muertos, pero esas áreas pueden requerir controladores y servicios adicionales antes de estar disponibles como funcionalidades completas.
