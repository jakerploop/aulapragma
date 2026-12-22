# Semana 09 · Interacciones con elementos web

- **Rama:** `version/09` (parte de `version/08`)
- **Sesión del sílabo:** Nº 9 (interacción con elementos del DOM · clic, escribir, seleccionar)

## Qué se añadió

- Al volver a la página de contacto con errores, la alerta general recibe el foco
  automáticamente (`app.js`), mejorando la experiencia con teclado y lectores de pantalla.
- **Capa visual 09:** realce de la alerta de error, transiciones de botones y estados `:active`/`:hover`.
- `aulapragma.css.version=09`.

## Cómo probar

1. Abrir `/contacto` y enviar el formulario vacío: la alerta queda enfocada y se listan los errores.
2. Ejecutar `npx selenium-side-runner selenium/aulapragma.side` o `NavegadorWebDriverTest`.
