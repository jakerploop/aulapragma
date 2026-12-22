# AulaPragma · Academia web de cursos de programación

Proyecto formativo de la unidad didáctica **Testing y Automatización de Pruebas Funcionales**
(IESTP «Manuel Núñez Butrón» – Juliaca, periodo 2026-II). La aplicación evoluciona durante
16 semanas en 16 ramas (`version/01` a `version/16`), sumando funcionalidad, pruebas
automatizadas, accesibilidad, SEO y capas visuales acumulativas.

- **Stack:** Java 21 · Spring Boot 4.2 · Thymeleaf · Maven
- **Pruebas:** JUnit 5 · Mockito · Spring Boot Test + HttpClient · Postman/Newman · Selenium · TestNG · H2

## Cómo ejecutar

```powershell
.\mvnw.cmd spring-boot:run
```

Abre <http://localhost:8080>. Para ejecutar la suite de pruebas:

```powershell
.\mvnw.cmd test
```

## Estado de las ramas

| Semana | Rama | Tema | Estado |
|--------|------|------|--------|
| 01 | `version/01` | Fundamentos y diseño de pruebas | Completada |
| 02 | `version/02` | Diseño de pruebas unitarias | Completada |
| 03 | `version/03` | JUnit 5 y Mockito | Completada |
| 04 | `version/04` | Integración y Postman | Completada |
| 05 | `version/05` | Automatización con Newman y capa visual 05 | Completada |
| 06 | `version/06` | Pruebas con Selenium IDE y capa visual 06 | Completada |
| 07 | `version/07` | Selenium WebDriver y Cross Browser | Completada |
| 08 | `version/08` | Elementos y localizadores | Completada |
| 09–16 | `version/09` … `version/16` | Interacciones, esperas, POM, TestNG, base de datos y proyecto final | Pendiente (Partes 3–4) |

> El avance se organiza en cuatro partes: **Parte 1** (semanas 01–04), **Parte 2** (05–08),
> **Parte 3** (09–12) y **Parte 4** (13–16).

## Documentación

- `docs/silabo/README.md` — correspondencia entre el sílabo y las 16 ramas.
- `docs/versions/` — resumen técnico de cada semana.
- `docs/pruebas/` — diseño de casos de prueba.
