# Semana 02 · Diseño de pruebas unitarias

- **Rama:** `version/02` (parte de `version/01`)
- **Sesiones del sílabo:** Nº 1 (diseño de casos de prueba) y Nº 2 (camino básico y cobertura)
- **Indicador:** C5.IL1 · **Instrumento:** rúbrica

## Qué se construyó

- **Catálogo ampliado a 6 cursos** (2 por nivel) con ficha completa: descripción, nivel, duración,
  valoración, temáticas, instructor, precio, objetivo y temario.
- **Búsqueda y filtro por nivel** en `/cursos?q=…&nivel=…`:
  - Ignora mayúsculas, tildes y espacios; varias palabras se combinan con Y.
  - Nivel vacío, nulo o «Todos» no filtra; un nivel desconocido devuelve lista vacía.
  - Estado vacío amigable cuando no hay coincidencias y contador de resultados con `aria-live`.
- **Detalle del curso** `/cursos/1` … `/cursos/6`: descripción, objetivo, temario desplegable
  (`<details>`), precio, inscripción simulada y botón para compartir.
- **Página 404** amigable con buscador rápido y cursos sugeridos; un id inexistente lanza
  `CursoNoEncontradoException` y se resuelve con `ManejadorErroresWeb`.
- Las tarjetas muestran nivel, valoración, temáticas, duración, instructor, precio y enlace al detalle.
- `aulapragma.css.version=02` → `estilos.css?v=02` y `app.js?v=02`.

## Diseño de las pruebas unitarias

Servicio probado: `CursoService` (sin Spring, sin base de datos; se instancia con `CursoRepository` real).

| Técnica | Aplicación |
|---------|------------|
| Particiones de equivalencia | `q`: vacío/espacios · texto válido · sin coincidencias. `nivel`: válido · «Todos»/vacío · desconocido |
| Valores límite | `id`: 0 y 7 (fuera de rango) · 1 y 6 (extremos válidos); `q`: nulo, `""`, `"   "` |
| Camino básico | `buscar` = filtrar nivel (si aplica) → filtrar cada término → unir resultados |

| ID | Caso | Resultado esperado | Prueba |
|----|------|--------------------|--------|
| CP-05 | Listar catálogo | 6 cursos con ids 1..6 | `listaSeisCursosOrdenados` |
| CP-06 | Listar niveles | Principiante, Intermedio, Avanzado | `listaNivelesDisponibles` |
| CP-07 | Obtener curso id 2 | «Spring Boot en práctica» | `obtieneCursoExistentePorId` |
| CP-08 | Obtener id 0 y 7 | `CursoNoEncontradoException` | `lanzaExcepcionCuandoElIdNoExiste` |
| CP-09 | Buscar `null`, `""`, `"   "`, nivel «Todos» | 6 cursos | `buscarSinFiltrosDevuelveTodoElCatalogo` |
| CP-10 | Buscar con mayúsculas, tildes y espacios | `[2]` y `[3, 6]` | `buscarIgnoraMayusculasTildesYEspacios` |
| CP-11 | Buscar por temática e instructor | `[3, 5]` y `[2]` | `buscarPorTematicaEInstructor` |
| CP-12 | Varias palabras (Y lógico) | `[4]` y `[3, 5]` | `buscarConVariasPalabrasExigeTodas` |
| CP-13 | Filtrar por cada nivel | `[1,4]`, `[2,3]`, `[5,6]` | `filtraPorNivel` |
| CP-14 | Texto + nivel | `[3]`, `[5,6]`, `[]` | `combinaTextoYNivel` |
| CP-15 | Nivel desconocido | lista vacía | `nivelDesconocidoDevuelveListaVacia` |
| CP-16 | Texto sin coincidencias | lista vacía | `busquedaSinCoincidenciasDevuelveListaVacia` |
| CP-17 | Destacados | ids 1, 2, 3 | `listarDestacadosDevuelveLosTresPrimeros` |

## Resultado

```text
CursoServiceTest   13 pruebas  ·  ArranqueWebTest 3  ·  AulaPragmaApplicationTests 1
Total ejecutado: 17 pruebas en verde
```

```powershell
git switch version/02
.\mvnw.cmd test
```
