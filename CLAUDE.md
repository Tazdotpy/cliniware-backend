# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project state

Cliniware is a Spring Boot 4.1 / Java 21 backend, currently at initial scaffold stage: only the
application entry point (`CliniwareApplication`) and a context-load smoke test exist under
`src/`. There is no README. When adding the first real features (entities, controllers, security
config, etc.), follow the package root `com.cliniware.cliniware` and the conventions below inferred
from `pom.xml` and `application.properties`.

## Commands

Use the Maven wrapper (`./mvnw`), not a system-installed Maven.

- Build: `./mvnw clean install`
- Run the app locally: `./mvnw spring-boot:run` (serves on port `8082`, see `application.properties`)
- Run all tests: `./mvnw test`
- Run a single test class: `./mvnw test -Dtest=CliniwareApplicationTests`
- Run a single test method: `./mvnw test -Dtest=CliniwareApplicationTests#contextLoads`
- Package a jar: `./mvnw package`

## Architecture

- **Stack**: Spring Boot 4.1 (`spring-boot-starter-webmvc`, `-data-jpa`, `-security`, `-validation`),
  Lombok for boilerplate reduction, JJWT (`io.jsonwebtoken`, v0.11.5 — `jjwt-api`/`jjwt-impl`/`jjwt-jackson`)
  for token-based auth. Expect the eventual security setup to be a stateless JWT filter chain
  rather than session-based auth, since JWT secret/expiration are already defined in config.
- **Persistence**: Spring Data JPA. `application.properties` currently points at MySQL
  (`com.mysql.cj.jdbc.Driver`, `MySQLDialect`) via a local `cliniware_db` database, but `pom.xml`
  only declares runtime drivers for **MSSQL** (`mssql-jdbc`) and **MariaDB** (`mariadb-java-client`) —
  there is no `mysql-connector-j` dependency. Reconcile this before relying on the datasource: either
  add the MySQL driver or switch `application.properties` to MariaDB (MariaDB's driver is
  MySQL-protocol-compatible, so `mariadb-java-client` may already work with the given JDBC URL/driver
  class, but this hasn't been verified in this codebase).
  `spring.jpa.hibernate.ddl-auto=update` is set, so schema changes via entities auto-apply to the
  configured database on startup — be careful with this in anything beyond local dev.
- **Domain**: comment in `application.properties` (`cliniware.jwt.secret`) indicates this is a
  medical/clinic system ("Dominican Republic Medical System"), which should inform naming and
  domain modeling choices (patients, appointments, clinical records, etc.) as the app grows.
- **Package root**: `com.cliniware.cliniware` under `src/main/java` — new code (controllers,
  services, repositories, entities, security config) should live in sub-packages here (e.g.
  `com.cliniware.cliniware.controller`, `.service`, `.repository`, `.entity`, `.security`), following
  standard Spring Boot layering since no alternate structure exists yet to override this default.
- **Config**: `src/main/resources/application.properties` holds datasource, JPA, server port, and
  JWT settings in plain text (including credentials/secret) — treat as local/dev-only config; use
  environment variables or profile-specific properties files before this touches production.
