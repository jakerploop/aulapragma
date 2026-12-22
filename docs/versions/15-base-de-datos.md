# Semana 15 · Pruebas con base de datos (H2)

- **Rama:** `version/15` (parte de `version/14`)
- **Sesión del sílabo:** Nº 15 (estrategias de aislamiento · pruebas basadas en datos · conectividad y consultas a BD)

## Qué se añadió

- Dependencias de prueba `spring-boot-starter-jdbc` y `com.h2database:h2`.
- `BaseDatosTest` con H2 en memoria (`jdbc:h2:mem:aulapragma`) y `JdbcTemplate`:
  - Crea la tabla `cursos` y carga el catálogo real (`CursoRepository`).
  - Verifica 6 cursos, duración total 154 horas, 2 cursos por nivel, precios (1 gratis y 5 pagados),
    instructor de Selenium y rechazo de ids duplicados por clave primaria.
- **Capa visual 15:** tarjetas de datos del proyecto en «Acerca de».
- `aulapragma.css.version=15`.

## Cómo probar

```powershell
.\mvnw.cmd test -Dtest=BaseDatosTest
```
