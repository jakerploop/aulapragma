# Semana 10 · Localizadores avanzados

- **Rama:** `version/10` (parte de `version/09`)
- **Sesión del sílabo:** Nº 10 (localizadores relativos · `<select>`)

## Qué se añadió

- Atributos `data-testid` estables para automatización:
  - `buscador-cursos`, `boton-buscar`
  - `filtro-todos`, `filtro-principiante`, `filtro-intermedio`, `filtro-avanzado`
- **Capa visual 10:** margen de desplazamiento para anclas, variedad en tarjetas y borde superior al pasar el cursor.
- `aulapragma.css.version=10`.
- Pruebas: `CapaWebTest` verifica la presencia de `data-testid`.

## Cómo probar

```powershell
.\mvnw.cmd test -Dtest=CapaWebTest
```
