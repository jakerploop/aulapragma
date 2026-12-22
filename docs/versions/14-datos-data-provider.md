# Semana 14 · Pruebas basadas en datos (DataProvider)

- **Rama:** `version/14` (parte de `version/13`)
- **Sesión del sílabo:** Nº 14 (anotaciones y aserciones · manejo de datos con TestNG DataProvider)

## Qué se añadió

- `PruebasDatosTest`: equivalente ligero de `DataProvider` con JUnit 5:
  - `@ParameterizedTest` + `@MethodSource` sobre los 6 cursos (id, título, nivel, precio, temario y valoración).
  - `@CsvSource` para niveles (3 filas), búsquedas (4 filas) y combinaciones texto + nivel (4 filas).
  - Total: **17 ejecuciones** independientes.
- **Capa visual 14:** insignias de nivel, fichas redondeadas y panel de inscripción con degradado.
- `aulapragma.css.version=14`.

## Cómo probar

```powershell
.\mvnw.cmd test -Dtest=PruebasDatosTest
```
