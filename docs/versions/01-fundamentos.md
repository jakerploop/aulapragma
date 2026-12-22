# Semana 01 · Fundamentos y diseño de pruebas

- **Rama:** `version/01`
- **Sesión del sílabo:** Socialización del sílabo y sesión Nº 1
- **Indicador de logro:** C5.IL1. Describe técnicas de desarrollo de script en función del proceso formal de pruebas.
- **Instrumento:** Lista de cotejo

## Contenido de la semana

1. **QA, QC y testing.** La calidad se planifica (QA), se verifica el producto (QC) y se
   ejecutan pruebas que comparan lo esperado con lo obtenido (testing).
2. **Tipos de pruebas.** Unitarias, de integración, funcionales (E2E), de regresión, de
   humo, de aceptación y no funcionales (accesibilidad, rendimiento, seguridad).
3. **Automatización.** Solo se automatiza lo que aporta valor: flujos estables, repetitivos
   y de alto riesgo, con pruebas que fallan por la regla de negocio y no por el entorno.
4. **Diseño de casos de prueba.** Cada caso tiene identificador, precondición, datos de
   entrada, pasos, resultado esperado y criterio de aceptación.

## Criterios de aceptación de la versión 01

| ID | Criterio | Evidencia |
|----|----------|-----------|
| CA-01 | La portada responde con HTTP 200 y muestra la marca AulaPragma | `ArranqueWebTest.laPortadaRespondeYpresentaElCatalogoInicial` |
| CA-02 | La portada presenta los 3 cursos iniciales del catálogo | mismo test |
| CA-03 | El catálogo `/cursos` lista los 3 cursos | `ArranqueWebTest.elCatalogoListaTresCursosEnLaVersionInicial` |
| CA-04 | Cada página tiene exactamente un `h1` | ambos tests |
| CA-05 | Los recursos estáticos (`estilos.css`, `app.js`) se sirven con HTTP 200 | `ArranqueWebTest.losRecursosEstaticosEstanDisponibles` |
| CA-06 | La aplicación arranca con el contexto de Spring completo | `AulaPragmaApplicationTests.contextLoads` |

## Qué se construyó

- Proyecto Maven **AulaPragma** sobre Spring Boot 4.2.1, Java 21, Thymeleaf.
  - Se corrigió el conflicto de la base inicial: el `pom.xml` del zip fijaba
    `junit-jupiter-engine 5.12.2`, incompatible con el motor JUnit que gestiona Spring Boot.
    Ahora las versiones las administra el *starter parent*.
- Paquete `pe.edu.iesptecnojuliaca.aulapragma` con:
  - `model.Curso` (versión inicial: id, título, resumen, nivel, duración, instructor).
  - `repository.CursoRepository` con 3 cursos en memoria.
  - `service.CursoService` con `listarCursos`, `listarDestacados` y `buscarPorId`.
  - `controller.PortadaController` con `GET /` y `GET /cursos`.
  - `config.GlobalModelAdvice` que inyecta `cssVersion` (`?v=01`) en las vistas.
- Vistas Thymeleaf: `fragmentos/layout.html` (head, cabecera, pie, tarjeta de curso, scripts),
  `index.html` (hero + cursos destacados) y `cursos.html` (listado simple).
- Recursos: `static/css/estilos.css` (sistema visual base y navegación responsive),
  `static/js/app.js` (apertura/cierre básico del menú móvil), `static/favicon.svg`.
- Base semántica y accesible: `lang="es"`, enlace «Saltar al contenido», un solo `h1`,
  `aria-expanded`/`aria-controls` en el botón de menú, `aria-current` en la navegación,
  tarjetas etiquetadas con `aria-labelledby`.

## Pruebas de la semana

| Archivo | Tipo | Casos |
|---------|------|-------|
| `AulaPragmaApplicationTests` | Arranque de contexto | 1 |
| `ArranqueWebTest` | Humo / integración HTTP con `HttpClient` | 3 |
| **Total** | | **4** |

Diseño detallado de casos: `docs/pruebas/01-casos-de-prueba.md`.

## Comandos

```powershell
git switch version/01
.\mvnw.cmd test
.\mvnw.cmd spring-boot:run
```
