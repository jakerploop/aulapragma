# Semana 11 · Sincronización y esperas

- **Rama:** `version/11` (parte de `version/10`)
- **Sesión del sílabo:** Nº 11 (esperas implícitas, explícitas y fluidas)

## Qué se añadió

- En `app.js`, al enviar los formularios (contacto, tareas y buscador) el botón recibe
  `aria-busy="true"` y muestra «Procesando…» con un indicador animado, mientras se espera la respuesta.
- **Capa visual 11:** indicador de carga (`@keyframes girar`) y desplazamiento suave.
- `aulapragma.css.version=11`.
- En `docs/INFORME.md` se describe el uso de esperas de Selenium (`WebDriverWait`).

## Cómo probar

Enviar el formulario de contacto y observar el estado del botón; ejecutar `.\mvnw.cmd test`.
