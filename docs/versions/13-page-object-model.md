# Semana 13 · Page Object Model

- **Rama:** `version/13` (parte de `version/12`)
- **Sesión del sílabo:** Nº 13 (Page Object Model · organización del proyecto de pruebas)

## Qué se añadió

- Page Objects en `src/test/java/.../webdriver/pages/`:
  - `InicioPage`: abrir portada y obtener título.
  - `CatalogoPage`: abrir catálogo filtrado, título, tarjetas y enlace del primer curso.
  - `DetalleCursoPage`: abrir detalle, título y título de pestaña.
- `NavegadorWebDriverTest` ahora usa estos Page Objects (flujo más legible y mantenible).
- **Capa visual 13:** equilibrio tipográfico y ajuste de rejilla en pantallas grandes.
- `aulapragma.css.version=13`.

## Cómo probar

```powershell
.\mvnw.cmd test -Dtest=NavegadorWebDriverTest
```
