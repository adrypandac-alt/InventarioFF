# Registro de cambios

| Cambio | Motivo | Verificación |
|---|---|---|
| Navegación Compose/pantallas | Implementar flujo manteniendo paleta | Compilación y uso manual |
| Room, DAO, entidad, repository | Persistencia local | 2 instrumentadas |
| ViewModel/StateFlow/eventos | Estado compartido y operaciones async | Suite y UI |
| Validación, filtros y códigos | Cubrir casos normal/límite/error | Tests unitarios |
| Nombre 3–50, donante <=60, cantidad <=9999 | Alinear reglas con consigna/modelo consultado | 7 tests de validador, capturas 27–29, build exitoso |

Respaldo previo documentado: `C:\Users\adryp\Documents\InventarioFF_BACKUP_20261206_182829`. Es respaldo de proyecto; no se confirmó que incluya la base del AVD. Tras instalar APK actual, los datos visibles difirieron de las capturas históricas; no se determinó causalidad definitiva.


## Recuperación de ejemplos en AVD
Tras confirmar que la base actual no contenía los cinco registros, se eliminaron solo los temporales autorizados y se reingresaron por UI los cinco valores demostrados en capturas previas. El AVD volvió a mostrar 5/27; códigos reasignados FF-0003–FF-0007. No se recuperó la base antigua ni se tocaron filas originales (no estaban presentes). Capturas actuales 35–37.


## Índice de rutas completo

Consulta el [índice central de rutas absolutas](C:/Users/adryp/OneDrive/Desktop/MOVILES/InventarioFF/ENTREGAS/INFORME_INTEGRAL/RUTAS_ARCHIVOS.md).

# Actualización de accesibilidad semántica — 6 dic. 2026 (hora Ecuador)
- Las acciones repetidas en las tarjetas ahora describen el nombre del bien asociado (consultar, editar y eliminar) para distinguirlas con lectores de pantalla.
- El selector de categoría anuncia la opción actual, igual que el selector de estado.
- El apoyo/validación de observaciones se marca como región dinámica para anunciar cambios.
- Se añadieron recursos accesibles a `app/src/main/res/values/strings.xml`. No cambia el texto ni el diseño visible.
- Verificación posterior: `:app:testDebugUnitTest`, `:app:connectedDebugAndroidTest` y `:app:assembleDebug` terminaron en `BUILD SUCCESSFUL` el 6 dic. 2026 hora Ecuador (el XML del AVD tiene sello UTC del 7 dic.) en `InventarioFF_Tablet` API 37. Advertencia no bloqueante: protobuf usa `sun.misc.Unsafe`, método marcado para retirada futura.

# Encabezados de autor en Kotlin y paquete v4 — 6 dic. 2026 (hora Ecuador)
- Se compararon los 18 archivos Kotlin actuales contra el paquete v3. Tras ignorar comentarios `//` y líneas en blanco, el contenido de código coincide en los 18; no se detectaron cambios funcionales Kotlin.
- Compilación y pruebas: `:app:testDebugUnitTest :app:connectedDebugAndroidTest :app:assembleDebug --console=plain` — `BUILD SUCCESSFUL`, 16 unitarias + 2 instrumentadas aprobadas, AVD API 37.
- Se generó `InventarioFF_COMPLETO_20261207_v4.zip` con las exclusiones de v3 y se compiló su copia extraída. Ver hashes y ubicación en `VERIFICACION_ENTREGA.md`; XML en `REPORTES_XML/20261207_v4`.

