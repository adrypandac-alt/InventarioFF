# Guion audiovisual propuesto para revisión

**Duración objetivo:** hasta 3 min, criterio preventivo ante discrepancia de 3 vs 5 min en instrucciones. El estudiante debe presentarse con su nombre al inicio y grabar; no hay video ni enlace generado.

| Tiempo | Mostrar | Explicar/probar |
|---|---|---|
| 0:00–0:12 | Emulador y nombre del estudiante | “Soy Adrian Carvajal; presento InventarioFF…” (confirmar escritura del nombre con el estudiante antes de grabar) |
| 0:12–0:35 | Login y menú | Login de demostración; tres fallos/bloqueo solo si hay tiempo y entorno de pruebas |
| 0:35–0:55 | Android Studio: `InventarioViewModel`, `InventarioUiState` | StateFlow, eventos y persistencia Room; no mostrar secretos |
| 0:55–1:20 | Navegación Compose y formulario | `NavHost`, rutas y argumentos; campos, callbacks, reglas de cantidad |
| 1:20–1:45 | Código `validarBien` junto a emulador | Caso normal y límites: mínimo 1, máximo 9999; inválido 0/10000. Usar registro temporal desechable |
| 1:45–2:10 | Lista, búsqueda y filtro | `LazyColumn`, búsqueda sin case, resumen. No afirmar 5 bienes actuales si el AVD no los tiene |
| 2:10–2:35 | Detalle, edición y eliminación temporal | Cancelar/guardar, confirmar eliminación y Deshacer; no borrar bienes ajenos |
| 2:35–2:55 | Resultado de Gradle/JUnit | 18 pruebas aprobadas y advertencias no bloqueantes; distinguir automatizadas/manuales |
| 2:55–3:00 | Cierre | Aprendizaje y limitación de persistencia observada |

Aplicar técnica muestra–explica–prueba: cada escena evidencia pantalla/código, explica el diseño y ejecuta una acción. Si se usa el AVD actual, mostrar los datos que existen en esa ejecución; no simular los cinco ejemplos históricos.

## Índice de rutas completo

Consulta el [índice central de rutas absolutas](C:/Users/adryp/OneDrive/Desktop/MOVILES/InventarioFF/ENTREGAS/INFORME_INTEGRAL/RUTAS_ARCHIVOS.md).

