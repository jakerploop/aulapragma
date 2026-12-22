# AulaPragma · Academia web de cursos de programación

Proyecto formativo de la unidad didáctica **Testing y Automatización de Pruebas Funcionales**
(IESTP «Manuel Núñez Butrón» – Juliaca, 2026-II). Aplicación web ligera construida con
**Java 21 · Spring Boot 4.2.1 · Thymeleaf · Maven**, con 16 versiones semanales en ramas
`version/01` a `version/16`.

📘 **Informe general completo:** [`docs/INFORME.md`](docs/INFORME.md)

## Cómo ejecutar

```powershell
.\mvnw.cmd spring-boot:run
```

Abre <http://localhost:8080>. Para ejecutar las pruebas:

```powershell
.\mvnw.cmd test
```

Con la aplicación levantada, pruebas de API con Newman (requiere Node):

```powershell
npm install
npm run test:api
```

## Ramas

| Semana | Rama | Tema |
|--------|------|------|
| 01 | `version/01` | Fundamentos y diseño de pruebas |
| 02 | `version/02` | Diseño de pruebas unitarias |
| 03 | `version/03` | JUnit 5 y Mockito |
| 04 | `version/04` | Integración y Postman |
| 05 | `version/05` | Automatización con Newman y capa visual 05 |
| 06 | `version/06` | Selenium IDE y capa visual 06 |
| 07 | `version/07` | Selenium WebDriver y Cross Browser |
| 08 | `version/08` | Elementos y localizadores |
| 09 | `version/09` | Interacciones web y foco accesible |
| 10 | `version/10` | Localizadores avanzados (`data-testid`) |
| 11 | `version/11` | Sincronización y esperas |
| 12 | `version/12` | Excepciones y diagnóstico |
| 13 | `version/13` | Page Object Model |
| 14 | `version/14` | Pruebas basadas en datos (DataProvider) |
| 15 | `version/15` | Pruebas con base de datos H2 |
| 16 | `version/16` | Proyecto final (página 500, impresión, movimiento reducido, documentación) |

Cada rama `version/NN` es acumulativa (parte de la anterior) y `main` coincide con `version/16`.
También están las etiquetas `v01` … `v16` y las ramas auxiliares `desarrollo`, `entrega` e `interface`.
Para revisar una semana concreta en GitHub: `https://github.com/jakerploop/aulapragma/tree/version/09` (cambia `09` por la semana).

## Documentación

- [`docs/INFORME.md`](docs/INFORME.md) — informe general, rutas, pruebas y publicación.
- [`docs/silabo/README.md`](docs/silabo/README.md) — correspondencia sílabo ↔ ramas.
- `docs/versions/` — resumen de cada semana.
- `docs/pruebas/01-casos-de-prueba.md` — casos de prueba de la semana 01.
- `selenium/README.md` — Selenium IDE/WebDriver y excepciones frecuentes.

## Estructura breve

```text
src/main/java/.../aulapragma/   controladores, servicios, repositorios en memoria, modelos
src/main/resources/templates/ index, cursos, curso-detalle, ruta, acerca, contacto, error/404 y 500
src/main/resources/static/    css/estilos.css, js/app.js, robots.txt, favicon.svg
src/test/java/.../            pruebas unitarias, integración HTTP, H2 y Selenium WebDriver
postman/                      colección Postman (9 peticiones, 18 aserciones)
selenium/                     aulapragma.side (Selenium IDE) y guía de excepciones
```
