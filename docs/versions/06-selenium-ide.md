# Semana 06 · Selenium IDE y capa visual 06

- **Rama:** `version/06` (parte de `version/05`)
- **Sesión del sílabo:** Nº 6 (introducción a las pruebas funcionales · Selenium IDE)

## Qué se añadió

- `selenium/aulapragma.side`: proyecto Selenium IDE con 4 pruebas y 1 suite:
  1. Portada y navegación al catálogo.
  2. Buscar curso y filtrar por nivel.
  3. Detalle de curso e inscripción simulada.
  4. Contacto: validación de errores.
- **Capa visual 06:** realce de tarjetas al pasar el cursor y foco visible en todos los controles.
- `aulapragma.css.version=06`.

## Cómo probar

Abrir `selenium/aulapragma.side` en Selenium IDE (con la aplicación en `http://localhost:8080`) o:

```powershell
npx selenium-side-runner selenium/aulapragma.side --base-url http://localhost:8080
```
