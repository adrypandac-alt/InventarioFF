# Matriz de casos de prueba ejecutados

Datos fuente: XML originales de Gradle (16 unitarias, 2 instrumentadas). Estado verde significa que el caso fue ejecutado y pasó; no infiere cobertura de UI adicional.

| ID | Tipo | Caso / método | Resultado esperado | Resultado real |
|---|---|---|---|---|
| U01 | Unit | `rechazaCantidadCeroNegativaYFueraDelLimite` | Rechazar 0, negativo y >9999 | Aprobado |
| U02 | Unit | `categoriaDebeEstarEnCatalogo` | Rechazar categoría inválida | Aprobado |
| U03 | Unit | `aceptaCantidadMinimaYMaxima` | Aceptar 1 y 9999 | Aprobado |
| U04 | Unit | `limitaNombreDonanteYObservaciones` | Aplicar límites de campos | Aprobado |
| U05 | Unit | `nombreDebeTenerEntreTresYCincuentaCaracteres` | Aceptar/rechazar límite de nombre 3–50 | Aprobado |
| U06 | Unit | `aceptaDonanteEnElLimiteDeSesentaCaracteres` | Aceptar donante de 60 | Aprobado |
| U07 | Unit | `formularioVacioMuestraErroresObligatorios` | Errores en requeridos | Aprobado |
| U08 | Unit | `buscaPorCodigoSinDistinguirMayusculas` | Código ignora capitalización | Aprobado |
| U09 | Unit | `combinaTextoConFiltroDeCategoria` | Combinar texto/categoría | Aprobado |
| U10 | Unit | `buscaNombreSinDistinguirMayusculas` | Nombre ignora capitalización | Aprobado |
| U11 | Unit | `idsDiferentesGeneranCodigosNoRepetidos` | IDs producen códigos distintos | Aprobado |
| U12 | Unit | `codigoSigueElFormatoFfCuatroDigitos` | Formato FF-#### | Aprobado |
| U13 | Unit | `credencialCorrectaAutoriza` | Login válido autorizado | Aprobado |
| U14 | Unit | `bloqueaAlTercerIntentoPorTreintaSegundos` | Tercer fallo inicia bloqueo 30 s | Aprobado |
| U15 | Unit | `exitoReiniciaIntentosPrevios` | Acceso exitoso reinicia contador | Aprobado |
| U16 | Unit | `rechazaIntentoDuranteBloqueoSinReiniciarTiempo` | Mantener bloqueo activo | Aprobado |
| I01 | Instrumentada Room | `registroSobreviveAlCerrarYReabrirBase` | Persistir tras reabrir DB | Aprobado en `InventarioFF_Tablet (AVD) API 37` |
| I02 | Instrumentada Room | `eliminarYDeshacerRestauraElMismoRegistroYCodigo` | Undo conserva dato/ID/código | Aprobado en AVD API 37 |

## Pruebas manuales del emulador

| Caso | Observado | Evidencia |
|---|---|---|
| Login correcto/incorrecto y bloqueo | Ejecutado y aprobado en sesión previa | `CAPTURAS/01`–`05` |
| Formulario vacío | Errores visibles; revisar que la captura muestre todos los requeridos | `06`–`07` |
| Cantidad 1/stock bajo | Aceptada y resumen visible en sesión previa | `08` |
| Cantidad 0 | Rechazada en build límite actualizado | `27` |
| Cantidad 9999 | Alta temporal aceptada | `28` |
| Cantidad 10000 | Error 1–9999 mostrado | `29` |
| Búsqueda/filtro/detalle | Aprobado en sesión previa | `14`–`16` |
| Edición cancelada y guardada | Aprobadas en sesión previa | `18`–`20` |
| Confirmar eliminación | Diálogo identificó registro temporal; borrado completado | `30`,`32`; captura anterior `21` |
| Deshacer eliminación | Toque de acción restauró temporal FF-0002, qty 1; lista muestra 1/1 | `33` muestra aviso antes del toque; `34` prueba resultado. La imagen `31` no muestra aviso y no se usa |
| Rotación y cinco ejemplos | Aprobados en sesión anterior | `23`–`25`; no es estado actual tras instalación |

No hubo captura útil para el intento `26`; está archivada como inválida y excluida. Los bienes 5/27 constan actualmente en el AVD tras reingresarlos desde valores verificados; las capturas 35–37 son actuales, mientras 10–13 y 23–25 son históricas.


### Recuperación de ejemplos en el AVD

Se reingresaron por UI los cinco valores verificados en capturas anteriores; el total actual es 5 registros/27 unidades y los códigos nuevos son FF-0003–FF-0007. Capturas actuales: 35–37.



## Índice de rutas completo

Consulta el [índice central de rutas absolutas](C:/Users/adryp/OneDrive/Desktop/MOVILES/InventarioFF/ENTREGAS/INFORME_INTEGRAL/RUTAS_ARCHIVOS.md).

