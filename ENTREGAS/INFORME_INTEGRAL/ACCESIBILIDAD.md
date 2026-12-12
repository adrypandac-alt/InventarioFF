# Autoevaluación de Kotlin y accesibilidad

## Convenciones/código
Paquetes `data`, `data.local`, `domain.model`, `ui`, `ui.theme` separan responsabilidades. Tipos y funciones tienen nombres descriptivos en español; reglas usan constantes en mayúscula. Hay comentarios explicativos, no se midió cobertura. Arquitectura es por capas/MVVM ligera; no MVI estricto.

## Accesibilidad
Se usan componentes Material y textos visibles. Los selectores de categoría y estado anuncian su valor actual. Las acciones de detalle, edición y eliminación de cada tarjeta ahora incluyen el nombre del bien en su descripción accesible; los errores de observaciones se anuncian como región dinámica. Los campos muestran etiquetas y errores visibles.

La compilación y las pruebas automatizadas posteriores a estos cambios terminaron correctamente. Esto verifica que el código compila, pero no sustituye una evaluación con TalkBack.

## Verificación estática y contraste calculado
- Android Lint `:app:lintDebug`: `BUILD SUCCESSFUL`; 0 errores y 19 advertencias (6 dic. 2026, hora Ecuador). No aparecieron incidencias Lint de accesibilidad. Se archivaron los informes HTML, XML y SARIF en `REPORTES_XML/LINT_20261206`.
- Advertencias: 1 etiqueta redundante en AndroidManifest línea 17; 7 avisos de versiones disponibles (incluye Navigation Compose 2.10.2); 3 sugerencias de usar recursos plurales; 8 recursos sin uso. No se cambiaron Manifest, versiones ni recursos por estas advertencias.
- Contraste calculado a partir de los colores declarados en `PantallaInventario.kt`: texto morado `#59409E` sobre blanco `#FFFFFF` = 7.92:1; texto blanco sobre morado = 7.92:1; texto `#1F2B40` sobre blanco = 14.21:1; texto `#1F2B40` sobre tarjeta `#F2F5FA` = 13.00:1; morado sobre tarjeta = 7.25:1. Estos pares superan 4.5:1, pero no representan una auditoría de todos los estados, pantallas ni textos del sistema.

## Comprobación del emulador
Al cierre de esta auditoría, ADB reconoció `emulator-5556` como `device` y TalkBack estaba instalado, pero no habilitado. `pm path com.example.inventarioff` no devolvió una ruta de APK instalada; por tanto, no fue posible probar TalkBack dentro de la app en ese estado. No instalé ni reinstalé InventarioFF durante esta comprobación.

No hay resultado manual de TalkBack ni Accessibility Scanner, razón de contraste calculada ni medición automatizada de objetivos táctiles. El contraste morado/blanco no se certifica cuantitativamente. Parte de los textos están en `strings.xml`; no se completó extracción global ni localización. Estos puntos siguen pendientes y no se presentan como requisitos ya verificados.

## Índice de rutas completo

Consulta el [índice central de rutas absolutas](C:/Users/adryp/OneDrive/Desktop/MOVILES/InventarioFF/ENTREGAS/INFORME_INTEGRAL/RUTAS_ARCHIVOS.md).

