# Semana 08 · Elementos y localizadores

- **Rama:** `version/08` (parte de `version/07`)
- **Sesión del sílabo:** Nº 8 (localizadores tradicionales · selectores básicos · DOM)

## Qué se añadió

- `aria-current="true"` en el filtro de nivel activo («Todos» o un nivel).
- Aviso accesible de catálogo vacío con `role="status"` y `aria-live="polite"`.
- **Capa visual 08:** refuerzo de estados vacíos y foco del filtro activo.
- `aulapragma.css.version=08`.
- Pruebas: `CapaWebTest.filtroActivoMarcaAriaCurrentYAvisoDeCatalogoVacio`.

## Cómo probar

```powershell
.\mvnw.cmd test -Dtest=CapaWebTest
```
