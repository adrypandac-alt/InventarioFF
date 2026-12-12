# Resultados de pruebas

## Automatizadas (último XML disponible)
Comando ejecutado: `:app:testDebugUnitTest :app:connectedDebugAndroidTest :app:assembleDebug --console=plain`; ejecución v4 `BUILD SUCCESSFUL` en 22 s, 76 tareas (16 ejecutadas, 60 up-to-date). Ejecutado el 6 dic. 2026 hora Ecuador (7 dic. en el sello UTC del XML), emulador `InventarioFF_Tablet` API 37.

| Suite | Casos | Aprobados | Fallidos |
|---|---:|---:|---:|
| ValidacionBienTest | 7 | 7 | 0 |
| FiltroBienesTest | 3 | 3 | 0 |
| CodigoBienTest | 2 | 2 | 0 |
| LoginAttemptPolicyTest | 4 | 4 | 0 |
| InventarioDatabaseTest (AVD API 37) | 2 | 2 | 0 |
| **Total** | **18** | **18** | **0** |

Instrumentadas: persistir al cerrar/reabrir DB y borrar/restaurar conservando ID. Los cinco XML de esta ejecución están archivados en `REPORTES_XML/20261207_v4` (carpeta nombrada según el sello UTC); los reportes anteriores se conservan separados.

## Manuales
- Login/error/bloqueo/menú: aprobados en sesión anterior; capturas 01–05; autenticación de demostración.
- Campos vacíos: validación visible en sesión anterior; 06–07; revisar evidencia de cada campo.
- Cantidad 1 y alta normal/listado/búsqueda/filtro/detalle/edición: probados en estado anterior; 08–20.
- Cantidad 0 rechazada con límite actual: 27. Cantidad 9999 guardada: 28. Cantidad 10000 rechazada con mensaje 1–9999: 29.
- Confirmación de borrado identifica temporal: 30 y 32. Captura 33 muestra snackbar Deshacer antes del toque. Al pulsar acción, el árbol UI confirmó temporal restaurado y mensaje “Se restauró”; revisar la imagen 34 antes de usar como evidencia visual final.
- Rotación: 23–25 muestran sesión histórica 5/27; no afirmar estado posterior a instalación actual.

## Estado final del emulador
Inventario actual verificado tras reingresar los cinco ejemplos documentados: MantasPruebaMinima FF-0003, 1 (Ropa); Arroz FF-0004, 12 (Alimentos); Sillas FF-0005, 4 (Mobiliario); Mochilas FF-0006, 7 (Otros); Abrigos FF-0007, 3 (Ropa). Todos con donante Fase2 y estado Bueno. Resumen: 5 bienes, 27 unidades; bienes con stock bajo: 2.
El registro temporal FF-0002 fue eliminado antes de esta restauración. Los IDs originales no se recuperaron; la base actual asignó FF-0003 a FF-0007. Capturas actuales 35–37 muestran el listado por segmentos. Capturas 10–13 y 23–25 siguen siendo históricas.

## Advertencias
En la ejecución del proyecto original se mostró aviso de protobuf sobre `sun.misc.Unsafe`, método marcado para retirada futura; no bloqueó el build. Al compilar el ZIP extraído, Gradle informó que `libandroidx.graphics.path.so` no pudo strippearse y se empaquetó sin strip; tampoco bloqueó el build. La compilación extraída y los resultados se documentan en `VERIFICACION_ENTREGA.md`.

Android Lint adicional: `:app:lintDebug` terminó en `BUILD SUCCESSFUL`; 0 errores y 19 advertencias. Informes HTML/XML/SARIF en `REPORTES_XML/LINT_20261206`. No se actualizaron versiones sugeridas ni se retiraron recursos por estar fuera de la verificación solicitada.

## Índice de rutas completo

Consulta el [índice central de rutas absolutas](C:/Users/adryp/OneDrive/Desktop/MOVILES/InventarioFF/ENTREGAS/INFORME_INTEGRAL/RUTAS_ARCHIVOS.md).

