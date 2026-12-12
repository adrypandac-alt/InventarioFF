# Informe de integración de contenidos

InventarioFF reúne las competencias de interfaz, estado, eventos, navegación, reglas de negocio, persistencia y verificación automática en una aplicación de inventario. La pantalla Compose toma entradas del usuario; los eventos disparan operaciones del ViewModel; las reglas puras validan datos; el repositorio y Room guardan registros; el flujo reactivo actualiza listado y contadores. Navigation Compose conecta login, menú, listado, alta, detalle y edición.

## Relación con las partes del modelo de referencia

- **Taller 2:** alta de bienes, estado del formulario, eventos de interacción y recorrido entre pantallas.
- **Microcredencial 1:** convenciones Kotlin, separación de paquetes, modelo de estado compartido, accesibilidad evaluada y pruebas unitarias/instrumentadas.
- **Parcial I:** casos normal, límite y erróneo para formularios y cantidad, más edición/borrado/filtro.
- **Integración:** Room da persistencia local; StateFlow mantiene a la UI sincronizada; Navigation usa IDs de datos; Undo restaura el registro con su ID.

## Resultado y límites
El código y 18 pruebas automáticas aprobadas muestran integración técnica. Las capturas manuales complementan flujos de UI, pero parte de ellas son históricas. La lista 5/27 se reintrodujo desde valores documentados; los IDs actuales difieren de los originales. La prueba instrumentada de reabrir Room verifica persistencia a nivel de DB; no prueba copia de seguridad ni recuperación de la base original. Accesibilidad, servicio remoto y video quedan fuera de lo verificado.

## Conclusiones provisionales y aprendizajes para Claude

1. La combinación de Compose, navegación, ViewModel/StateFlow, repositorio y Room integra la UI con las reglas y la persistencia local; las operaciones no dependen solo del estado efímero de la pantalla.
2. Los 18 casos automatizados aprobados cubren validación, filtros, formato de código, política de login y persistencia/Undo. No sustituyen pruebas de accesibilidad ni todas las pruebas manuales.
3. La diferencia observada entre la lista histórica 5/27 y la base que aparece tras instalar la APK enseña que captura anterior, resultado de test de DB y estado actual del AVD son evidencias distintas. No se debe afirmar recuperación de la base anterior: se reingresaron registros desde evidencia visual y los IDs cambiaron.
4. La evaluación es técnicamente sólida para compilación e integración local, pero el cierre académico aún depende de resolver los datos de ejemplo, grabar el video y terminar la verificación de accesibilidad.


## Índice de rutas completo

Consulta el [índice central de rutas absolutas](C:/Users/adryp/OneDrive/Desktop/MOVILES/InventarioFF/ENTREGAS/INFORME_INTEGRAL/RUTAS_ARCHIVOS.md).

