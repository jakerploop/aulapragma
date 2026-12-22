# Semana 07 · Selenium WebDriver y Cross Browser

- **Rama:** `version/07` (parte de `version/06`)
- **Sesión del sílabo:** Nº 7 (instalación y configuración de Selenium Driver · Cross Browser)

## Qué se añadió

- Dependencia `selenium-java` 4.25.0 en alcance `test`.
- `NavegadorWebDriverTest`: prueba real en **Chrome, Edge y Firefox** en modo headless.
  - Abre la portada, comprueba el título, navega al catálogo filtrado (`?q=java&nivel=Principiante`)
    y al detalle del curso `/cursos/1`.
  - Si un navegador no está instalado, se omite automáticamente (assumption); no rompe la suite.
- **Capa visual 07:** sombra de cabecera y detalles de foco en migas.
- `aulapragma.css.version=07`.

## Cómo probar

```powershell
.\mvnw.cmd test -Dtest=NavegadorWebDriverTest
```

Selenium Manager descarga el driver adecuado en la primera ejecución.
