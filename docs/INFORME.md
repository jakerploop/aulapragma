# AulaPragma · Informe general del proyecto

## 1. ¿Qué es AulaPragma?

**AulaPragma** es una academia web de cursos de programación (Java, Spring Boot, testing y
automatización) construida como proyecto formativo de la unidad didáctica **Testing y
Automatización de Pruebas Funcionales** (IESTP «Manuel Núñez Butrón» – Juliaca, 2026-II).

- **Stack:** Java 21 · Spring Boot 4.2.1 · Thymeleaf · Maven Wrapper
- **Datos:** catálogo de 6 cursos en memoria (`CursoRepository`), tareas en memoria (`TareaRepository`)
- **Pruebas:** JUnit 5 · Mockito · Spring Boot Test + `HttpClient` · Selenium WebDriver 4 · H2/JdbcTemplate · Postman/Newman · Selenium IDE
- **Enfoque:** ligero y funcional, sin base de datos externa ni API REST separada.

## 2. Estructura del repositorio

```text
src/main/java/pe/edu/iesptecnojuliaca/aulapragma/
  AulaPragmaApplication.java
  config/GlobalModelAdvice.java          # inyecta cssVersion (?v=16) en todas las vistas
  controller/
    PortadaController.java               # GET /
    CursoController.java                 # GET /cursos (q, nivel), GET /cursos/{id}
    PaginaController.java                # GET /ruta, GET /acerca
    TareaController.java                 # POST /tareas, /tareas/{id}/completar, /tareas/{id}/eliminar
    ContactoController.java              # GET y POST /contacto
    ManejadorErroresWeb.java             # CursoNoEncontradoException → 404 amigable
  exception/                             # CursoNoEncontrado, TareaInvalida, TareaNoEncontrada
  model/                                 # Curso, FaseAprendizaje, Tarea
  repository/                            # CursoRepository (6 cursos), TareaRepository (en memoria)
  service/                               # CursoService, TareaService, ContactoService
src/main/resources/
  application.properties                 # spring.application.name=aulapragma, aulapragma.css.version=16
  templates/
    fragmentos/layout.html               # head, cabecera, pie, tarjetaCurso, jsonLdBase, scripts
    index.html                           # portada: hero, franja de calidad, destacados, gestor de tareas
    cursos.html                          # catálogo con buscador, filtros y estado vacío
    curso-detalle.html                   # ficha, inscripción simulada, compartir, temario
    ruta.html                            # 4 fases de aprendizaje
    acerca.html                          # misión, visión, método ABP, instructores, datos
    contacto.html                        # formulario validado, datos y FAQ
    error/404.html · error/500.html      # páginas de error amigables
  static/css/estilos.css                 # sistema visual completo (capas 01–16)
  static/js/app.js                       # menú móvil, inscripción, compartir, contador, foco, envío
  static/robots.txt · static/favicon.svg
src/test/java/pe/edu/iesptecnojuliaca/aulapragma/
  AulaPragmaApplicationTests.java           # contexto Spring (1)
  ArranqueWebTest.java                   # humo HTTP (3)
  service/CursoServiceTest.java          # unitarias catálogo/búsqueda (13)
  service/TareaServiceTest.java          # unitarias + Mockito tareas (9)
  service/ContactoServiceTest.java       # validación contacto (9)
  service/PruebasDatosTest.java          # basadas en datos (17 ejecuciones)
  integracion/IntegracionWebTest.java    # integración HTTP/PRG/HTML (9)
  integracion/CapaWebTest.java           # capas visuales, JSON-LD, accesibilidad (4)
  integracion/BaseDatosTest.java         # H2 + JdbcTemplate (4)
  webdriver/NavegadorWebDriverTest.java  # Selenium cross-browser (1)
  webdriver/pages/                       # Page Objects: Inicio, Catalogo, DetalleCurso
postman/AulaPragma.postman_collection.json  # 9 peticiones, 18 aserciones
selenium/aulapragma.side                    # Selenium IDE: 4 pruebas, 1 suite
selenium/README.md                       # excepciones y diagnóstico
package.json                             # npm run test:api (Newman)
docs/                                    # este informe, sílabo, versiones y casos
```

## 3. Rutas de la aplicación

| Ruta | Método | Qué hace |
|------|--------|----------|
| `/` | GET | Portada: hero, franja de calidad, 3 destacados, gestor de tareas, JSON-LD Organization + WebSite |
| `/cursos` | GET | Catálogo; parámetros `q` (texto sin tildes/mayúsculas, palabras con Y) y `nivel` |
| `/cursos/{id}` | GET | Detalle del curso; id inexistente → 404 con sugerencias; JSON-LD Course |
| `/ruta` | GET | Ruta de aprendizaje en 4 fases |
| `/acerca` | GET | Información institucional e instructores |
| `/contacto` | GET/POST | Formulario (nombre, correo, mensaje ≥ 10) + FAQ; PRG a `?enviado=1`; JSON-LD FAQPage |
| `/tareas` | POST | Crear tarea (título obligatorio ≤ 80); PRG a `/#tareas` |
| `/tareas/{id}/completar` | POST | Alterna pendiente/completada |
| `/tareas/{id}/eliminar` | POST | Elimina la tarea |
| `/css/estilos.css?v=16`, `/js/app.js?v=16` | GET | Recursos estáticos versionados |
| `/robots.txt` | GET | Indexación permitida |
| ruta desconocida | — | 404 (`error/404.html`) |

## 4. Evolución por ramas (16 semanas)

| Rama | Tema | Aporte |
|------|------|--------|
| `version/01` | Fundamentos | Base Spring Boot 4.2.1 + Thymeleaf, portada, catálogo de 3 cursos, estilos, menú móvil, 4 pruebas |
| `version/02` | Diseño de pruebas unitarias | 6 cursos, búsqueda/filtros, detalle, 404, `CursoServiceTest` (particiones, límites, caminos) |
| `version/03` | JUnit 5 y Mockito | Gestor de tareas, contacto validado, `TareaServiceTest` (Mockito) y `ContactoServiceTest` |
| `version/04` | Integración y Postman | `/ruta`, `/acerca`, capa HTML/SEO base, `IntegracionWebTest`, colección Postman |
| `version/05` | Newman | `package.json` con `npm run test:api`, `robots.txt`, JSON-LD CollectionPage/Course/FAQPage, capa visual 05 (franja de calidad + «Diseño v» en el pie) |
| `version/06` | Selenium IDE | `selenium/aulapragma.side` (4 pruebas), capa visual 06 |
| `version/07` | WebDriver / Cross Browser | `selenium-java` + `NavegadorWebDriverTest` en Chrome, Edge y Firefox headless, capa visual 07 |
| `version/08` | Localizadores | `aria-current` en filtro activo, aviso de catálogo vacío, capa visual 08 |
| `version/09` | Interacciones | Foco accesible en alerta de errores, transiciones, capa visual 09 |
| `version/10` | Localizadores avanzados | `data-testid` estables en buscador, botón y filtros, capa visual 10 |
| `version/11` | Esperas | Estado `aria-busy` y texto «Procesando…» al enviar, capa visual 11 |
| `version/12` | Excepciones y evidencias | `selenium/README.md` con excepciones frecuentes, capa visual 12 |
| `version/13` | Page Object Model | Page Objects `InicioPage`, `CatalogoPage`, `DetalleCursoPage` usados por el test WebDriver, capa visual 13 |
| `version/14` | Datos (DataProvider) | `PruebasDatosTest` con `@ParameterizedTest`/`@MethodSource`/`@CsvSource`, capa visual 14 |
| `version/15` | Base de datos | `BaseDatosTest` con H2 + `JdbcTemplate` (catálogo en tabla, SQL de integridad), capa visual 15 |
| `version/16` | Proyecto final | Página 500, estilos de impresión y movimiento reducido, documentación final; ramas `desarrollo`, `entrega`, `interface` |

Cada rama parte de la anterior; `main` avanza por *fast-forward* y coincide con la entrega final.

## 5. Cómo ejecutar la aplicación

Requisitos: JDK 21 o superior (probado con JDK 25 compilando a 21) y conexión a internet la
primera vez (Maven Wrapper descarga dependencias y Maven 3.9.16).

```powershell
git clone https://github.com/jakerploop/aulapragma.git
cd aulapragma
.\mvnw.cmd spring-boot:run
```

Abrir <http://localhost:8080>. En Linux/macOS usar `./mvnw spring-boot:run`.
Para empaquetar: `.\mvnw.cmd clean package` y ejecutar `java -jar target\aulapragma-0.0.1-SNAPSHOT.jar`.

## 6. Cómo ejecutar las pruebas

### 6.1 Suite completa JUnit 5 / Mockito / integración / H2 / Selenium

```powershell
.\mvnw.cmd test
```

Resultado esperado: **70 pruebas, 0 fallos, 0 errores**:

| Clase | Pruebas | Tipo |
|-------|---------|------|
| `AulaPragmaApplicationTests` | 1 | Contexto Spring |
| `ArranqueWebTest` | 3 | Humo HTTP |
| `CursoServiceTest` | 13 | Unitarias |
| `TareaServiceTest` | 9 | Unitarias + Mockito |
| `ContactoServiceTest` | 9 | Unitarias |
| `IntegracionWebTest` | 9 | Integración HTTP/PRG |
| `CapaWebTest` | 4 | Capa HTML/SEO/accesibilidad |
| `BaseDatosTest` | 4 | H2 + JdbcTemplate |
| `NavegadorWebDriverTest` | 1 | Selenium cross-browser |
| `PruebasDatosTest` | 17 (4 métodos parametrizados con 6 + 3 + 4 + 4 filas) | Basadas en datos |
| **Total** | **70** | |

También se puede ejecutar una clase concreta:

```powershell
.\mvnw.cmd test -Dtest=CursoServiceTest
.\mvnw.cmd test -Dtest=NavegadorWebDriverTest
```

> `NavegadorWebDriverTest` usa Selenium Manager para resolver el driver de Chrome, Edge o
> Firefox. Si un navegador no está instalado, se omite automáticamente.

### 6.2 Pruebas de API con Postman / Newman (semana 05)

Con la aplicación levantada en otra terminal:

```powershell
npm install
npm run test:api
```

Equivale a `npx newman run postman/AulaPragma.postman_collection.json` (también se puede importar
la colección en Postman). Resultado esperado: **9 peticiones, 18 aserciones en verde**.
Variable de colección: `baseUrl = http://localhost:8080`.

### 6.3 Selenium IDE (semana 06)

Abrir `selenium/aulapragma.side` en Selenium IDE, o ejecutar:

```powershell
npx selenium-side-runner selenium/aulapragma.side --base-url http://localhost:8080
```

### 6.4 Prueba manual rápida

1. Portada `/`: marca AulaPragma, 3 destacados, franja de calidad, gestor de tareas («0 de 0»).
2. Tareas: agregar una, marcarla como completada (contador «1 de 1»), reabrirla y eliminarla.
3. Cursos: buscar `testing` y filtrar `Intermedio` (1 resultado); buscar `python` (estado vacío).
4. Detalle `/cursos/2`: temario desplegable, «Inscribirme ahora» y «Compartir curso».
5. Contacto: enviar vacío (errores por campo y foco en la alerta); enviar válido (confirmación).
6. Visitar `/cursos/999` y `/ruta-inexistente`: página 404 amigable con buscador y sugerencias.
7. `/ruta` (4 fases), `/acerca` (instructores y datos), `/robots.txt`, `/estilos.css?v=16`.

## 7. Capas acumulativas de HTML, SEO y visuales

- **HTML/SEO (semanas 04–08):** `lang="es"`, enlace «Saltar al contenido», un único `h1`,
  `aria-current` en navegación, migas y filtros; tarjetas con `aria-labelledby`; regiones con
  `aria-live`; metadatos Open Graph/Twitter; JSON-LD `Organization`, `WebSite`, `WebPage`,
  `CollectionPage`, `Course` y `FAQPage`; `robots.txt`.
- **Visuales (semanas 05–16):** franja de calidad y versión de diseño «Diseño vNN» en el pie;
  realce de tarjetas y foco visible; refuerzo de estados vacíos; microinteracciones; localizadores
  visuales; estado de envío; alertas de diagnóstico; componentes reutilizables; insignias;
  datos consistentes; estilos de impresión y `prefers-reduced-motion`.
- El parámetro `?v=NN` en CSS y JS evita caché obsoleta entre versiones.

## 8. Ramas auxiliares

Además de `main` y `version/01`…`version/16`, el repositorio publica:

- `desarrollo`: integración del trabajo diario.
- `entrega`: versión estable de entrega.
- `interface`: rama de interfaz/estilos.

Todas parten del árbol final de `main` para facilitar la revisión. Además, las etiquetas
`v01` … `v16` marcan el commit de cada semana y las ramas `version/01` … `version/16` son
acumulativas: `version/NN` contiene exactamente lo construido hasta la semana `NN`.

## 9. Publicación en GitHub

```powershell
git remote add origin https://github.com/jakerploop/aulapragma.git   # si no existe
git push -u origin main
git push origin --all
```

Repositorio: <https://github.com/jakerploop/aulapragma>
