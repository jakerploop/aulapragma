# Semana 04 · Integración y Postman

- **Rama:** `version/04` (parte de `version/03`)
- **Sesión del sílabo:** Nº 4 (pruebas de integración · pruebas API y tipos de peticiones con Postman)
- **Indicador:** C5.IL2 · **Instrumento:** rúbrica

## Qué se construyó

- **Ruta de aprendizaje** `/ruta`: 4 fases con descripción, resultados esperados y cursos de cada
  fase (se obtienen del catálogo con `CursoService.obtenerPorId`).
- **Acerca de** `/acerca`: misión, visión, metodología ABP, instructores del catálogo y datos
  del proyecto. `CursoService.listarInstructores()` alimenta la lista.
- **404 amigable** reforzada: buscador rápido, cursos sugeridos y acciones. Un curso inexistente
  lanza `CursoNoEncontradoException` (resuelta por `ManejadorErroresWeb`); una URL desconocida
  la resuelve Spring Boot con `templates/error/404.html`.
- **Navegación responsive**: menú con Inicio, Cursos, Ruta, Acerca de y Contacto; cierre con
  `Escape` o al ampliar la ventana; pie reorganizado.
- **Capa HTML/SEO de la semana:** `aria-current` en migas y navegación, foco al contenido
  (`tabindex="-1"`), metadatos sociales (Open Graph y Twitter Card) en todas las páginas y
  **JSON-LD** de `Organization` + `WebSite` en la portada.
- **Colección Postman** `postman/AulaPragma.postman_collection.json`: 9 peticiones y 18 aserciones
  sobre páginas, filtros, 404 y formulario de contacto (verificada con Newman: 18/18 en verde).
- `aulapragma.css.version=04` → `estilos.css?v=04` y `app.js?v=04`.

> Enfoque ligero: no se añadió una API REST JSON separada; las pruebas de API se hacen sobre
> las páginas HTML y el formulario de contacto.

## Pruebas de la semana

| Archivo | Tipo | Casos |
|---------|------|-------|
| `IntegracionWebTest` | Integración HTTP con `HttpClient` (servidor real en puerto aleatorio, cookies y PRG) | 9 |
| `postman/AulaPragma.postman_collection.json` | Colección Postman (9 peticiones) | 9 |

| ID | Caso | Esperado | Prueba |
|----|------|----------|--------|
| CP-28 | GET `/`, `/ruta`, `/acerca`, `/contacto`, `/cursos` | 200, texto esperado, un solo `h1` | `paginasInformativasResponden200` |
| CP-29 | GET `/ruta` | 4 fases y enlaces a cursos | `rutaPresentaCuatroFases` |
| CP-30 | GET `/cursos?q=testing&nivel=Intermedio` y `/cursos/2` | 1 curso encontrado; ficha con temario | `catalogoFiltraYDetalleMuestraCurso` |
| CP-31 | GET `/cursos/999` y `/ruta-inexistente` | 404 con página amigable | `paginaNoEncontrada` |
| CP-32 | POST `/tareas`, completar y eliminar | Redirección 302 y estado actualizado en portada | `flujoTareasCrearCompletarEliminar` |
| CP-33 | POST `/tareas` con título vacío | Flash de error en portada; sin tareas | `tareaSinTituloMuestraError` |
| CP-34 | POST `/contacto` válido | 302 a `/contacto?enviado=1` y confirmación con nombre | `contactoValidoRedirigeYConfirma` |
| CP-35 | POST `/contacto` inválido | 200 con errores por campo y alerta enfocada | `contactoInvalidoMuestraErrores` |
| CP-36 | Portada | Open Graph, Twitter Card, JSON-LD Organization + WebSite | `portadaIncluyeCapaHtmlYSeo` |
| CP-37 | Colección Postman | 9 peticiones con aserciones en verde | `postman/AulaPragma.postman_collection.json` |

**Resultado:** 9 pruebas nuevas de integración · **Total acumulado: 44 pruebas JUnit en verde.**

```powershell
git switch version/04
.\mvnw.cmd test
.\mvnw.cmd spring-boot:run
# en otra terminal, con Newman (npm i -g newman) o desde Postman:
newman run postman/AulaPragma.postman_collection.json
```
