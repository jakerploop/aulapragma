# Semana 03 · JUnit 5 y Mockito

- **Rama:** `version/03` (parte de `version/02`)
- **Sesión del sílabo:** Nº 3 (pruebas unitarias AAA · frameworks · JUnit, anotaciones, aserciones)
- **Indicador:** C5.IL1 / C5.IL2 · **Instrumento:** rúbrica

## Qué se construyó

- **Gestor de tareas en la portada** (`#tareas`, patrón PRG):
  - Crear tarea con título obligatorio (máx. 80 caracteres, se recorta).
  - Completar/Reabrir (alterna estado) y eliminar tareas.
  - Contador accesible «X de Y tareas completadas» (`role="status"`, `aria-live="polite"`).
  - Mensajes de éxito/error con `role="status"` / `role="alert"` y foco en el error.
- **Página de contacto** (`/contacto`):
  - Formulario con nombre, correo y mensaje (mínimo 10 caracteres, máximo 1000).
  - Errores por campo, alerta general enfocada automáticamente y contador de caracteres en vivo.
  - Preguntas frecuentes desplegables y datos de contacto.
- **Capa de servicios:**
  - `TareaService` + `TareaRepository` en memoria + `TareaInvalidaException` / `TareaNoEncontradaException`.
  - `ContactoService.validar(...)` devuelve un `Map` campo → error; `ContactoController` usa PRG
    (`redirect:/contacto?enviado=1`) y muestra el aviso de éxito.
- Navegación: enlace «Contacto» y botón «Hablemos»; pie con columna «Atención».
- `aulapragma.css.version=03` → `estilos.css?v=03` y `app.js?v=03`.

## Pruebas de la semana

| Archivo | Técnica | Casos |
|---------|---------|-------|
| `TareaServiceTest` | JUnit 5 + Mockito (`@ExtendWith(MockitoExtension.class)`, `@Mock`, stubs, `verify`, `ArgumentCaptor`) | 9 |
| `ContactoServiceTest` | JUnit 5 puro: particiones y límites | 9 |

| ID | Caso | Esperado | Prueba |
|----|------|----------|--------|
| CP-18 | Crear tarea «  Practicar Mockito  » | Se guarda con id asignado, título recortado y pendiente | `crearTareaValidaLaGuardaPendienteConTituloLimpio` |
| CP-19 | Título `null`, `""`, `"   "` | `TareaInvalidaException`; no se llama al repositorio | `tituloNuloOVacioLanzaExcepcion` |
| CP-20 | Título de 80 / 81 caracteres | 80 se acepta; 81 lanza excepción | `tituloEnElLimiteSeAcepta`, `tituloMayorAlLimiteLanzaExcepcion` |
| CP-21 | Completar tarea existente | Cambia a completada y se guarda | `alternarCompletadaCambiaEstadoYGuarda` |
| CP-22 | Completar/eliminar tarea inexistente | `TareaNoEncontradaException` | `alternarTareaInexistenteLanzaExcepcion`, `eliminarTareaInexistenteLanzaExcepcion` |
| CP-23 | Contacto válido | Mapa vacío | `datosValidosDevuelvenMapaVacio` |
| CP-24 | Nombre / correo / mensaje obligatorios | Error por campo | `nombreEsObligatorio`, `correoEsObligatorio`, `mensajeEsObligatorio` |
| CP-25 | Correos mal formados | Error «válido» | `correoInvalidoEsRechazado` |
| CP-26 | Mensaje de 9 vs 10 caracteres | 9 error; 10 válido | `mensajeLimiteMinimo`, `espaciosExtremosNoCuentan` |
| CP-27 | Varios errores | Orden nombre, correo, mensaje | `variosErroresSeAcumulan` |

**Resultado:** 18 pruebas nuevas · **Total acumulado: 35 en verde**.

```powershell
git switch version/03
.\mvnw.cmd test
```
