# Casos de prueba · Semana 01

Técnica aplicada: **partición de equivalencia funcional sobre páginas** y **pruebas de humo**
del arranque. Los datos de entrada son rutas HTTP; la salida esperada es el código de estado
y el contenido mínimo renderizado.

| ID | Precondición | Entrada | Resultado esperado | Prueba automatizada |
|----|--------------|---------|--------------------|---------------------|
| CP-01 | Aplicación iniciada | `GET /` | HTTP 200 · marca AulaPragma · 3 cursos · un solo `h1` | `ArranqueWebTest.laPortadaRespondeYpresentaElCatalogoInicial` |
| CP-02 | Aplicación iniciada | `GET /cursos` | HTTP 200 · texto «Catálogo de cursos» · 3 cursos · un solo `h1` | `ArranqueWebTest.elCatalogoListaTresCursosEnLaVersionInicial` |
| CP-03 | Aplicación iniciada | `GET /css/estilos.css`, `GET /js/app.js` | HTTP 200 · contenido con `--marca` y `botonMenu` | `ArranqueWebTest.losRecursosEstaticosEstanDisponibles` |
| CP-04 | Clase de arranque configurada | — | El contexto de Spring carga sin errores | `AulaPragmaApplicationTests.contextLoads` |

## Resultado de la ejecución

```text
Tests run: 4, Failures: 0, Errors: 0, Skipped: 0
```
