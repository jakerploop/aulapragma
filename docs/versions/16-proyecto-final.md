# Semana 16 · Proyecto final

- **Rama:** `version/16` (parte de `version/15`) · coincide con `main`
- **Sesión del sílabo:** Nº 16 (sustentación de la automatización de una aplicación web)

## Qué se añadió

- Página `templates/error/500.html` (error interno amigable con enlaces de recuperación).
- **Capa visual 16:** estilos de impresión (`@media print`) y respeto por `prefers-reduced-motion`.
- `aulapragma.css.version=16`.
- Documentación final:
  - `docs/INFORME.md`: informe general del proyecto, rutas, ramas, capas y cómo ejecutar cada prueba.
  - `README.md` actualizado con todas las ramas y comandos.
  - `docs/versions/01-…` a `16-…`: una ficha breve por semana.
- `.gitignore` ignora `node_modules/` y `package-lock.json` (incorporado desde la semana 05).
- Ramas auxiliares `desarrollo`, `entrega` e `interface` y etiquetas `v01`…`v16`.

## Verificación final

```powershell
.\mvnw.cmd test                    # 70 pruebas, 0 fallos
npm install && npm run test:api    # con la app levantada: 9 peticiones, 18 aserciones
```
