# Semana 12 · Excepciones y diagnóstico

- **Rama:** `version/12` (parte de `version/11`)
- **Sesión del sílabo:** Nº 12 (`ElementNotVisibleException`, `NoSuchElementException`, `TimeoutException`)

## Qué se añadió

- `selenium/README.md`: guía de excepciones frecuentes en Selenium, causas y solución aplicada
  (localizadores estables, ventana definida, `scrollIntoView`, esperas explícitas).
- **Capa visual 12:** borde lateral en alertas (éxito/error), icono en errores de campo y
  limpieza de avisos vacíos.
- `aulapragma.css.version=12`.

## Cómo probar

```powershell
.\mvnw.cmd test
npx selenium-side-runner selenium/aulapragma.side --base-url http://localhost:8080
```
