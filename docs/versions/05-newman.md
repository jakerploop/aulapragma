# Semana 05 · Automatización con Newman y capa visual 05

- **Rama:** `version/05` (parte de `version/04`)
- **Sesión del sílabo:** Nº 5 (scripts y colecciones en Postman · automatizar un flujo API con Newman)

## Qué se añadió

- `package.json` con `npm run test:api` → `newman run postman/AulaPragma.postman_collection.json`.
- `static/robots.txt` con indexación permitida.
- JSON-LD: `WebPage` en la portada, `CollectionPage` en el catálogo, `Course` en el detalle y `FAQPage` en contacto.
- **Capa visual 05:** franja de calidad en la portada y texto «Diseño vNN» en el pie.
- `aulapragma.css.version=05` → `estilos.css?v=05` y `app.js?v=05`.
- Pruebas nuevas en `CapaWebTest` (JSON-LD, robots, franja de calidad).

## Cómo probar

```powershell
.\mvnw.cmd test -Dtest=CapaWebTest
# con la aplicación levantada:
npm install
npm run test:api
```
