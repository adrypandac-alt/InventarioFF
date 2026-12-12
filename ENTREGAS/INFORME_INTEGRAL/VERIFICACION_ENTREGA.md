# Verificación de APK y ZIP (6 dic. 2026, hora local Ecuador)

| Artefacto | Ubicación | Tamaño | SHA-256 |
|---|---|---:|---|
| Proyecto Android | InventarioFF_COMPLETO_20261206_v2.zip | 24371025 bytes | 523D1A042BEBC5C43F1D0DF8CBE2D154EB5255ADBD6C6013A031A55468B8D68F |
| APK debug | InventarioFF_debug_20261206_v2.apk | 12569923 bytes | 2A01A6F78782FEB6E3C9C7DBFC531A168C75C9424D6088B378E2A266030739DF |

El APK se copió desde app/build/outputs/apk/debug/app-debug.apk; el código fuente estaba compilado en la revisión previa con BUILD SUCCESSFUL en 19 s, ejecutando pruebas unitarias e instrumentadas y assembleDebug.

El ZIP incluye 619 entradas. Se extrajo a C:\Users\adryp\Documents\InventarioFF_ZIP_VERIFY_20261207_v2 y se compiló desde la copia extraída con :app:assembleDebug --console=plain: **BUILD SUCCESSFUL**, tiempo Gradle reportado 11 s, 37 tareas ejecutadas. Log: ZIP_BUILD_VERIFY_20261206_v2.log.

Entradas esenciales presentes: 5/5 (settings.gradle.kts, app/build.gradle.kts, version catalog, Gradle wrapper y manifest). Archivos/folders excluidos prohibidos encontrados: 0. SHA-256 del ValidacionBien.kt empaquetado/extracto coincide con fuente actual: **True**.

Advertencia de la compilación extraída: no se pudo strippear libandroidx.graphics.path.so; Gradle la empaquetó sin strip. No bloqueó el build.

# Versión 4 — 6 dic. 2026 (hora Ecuador; sello UTC 2026-12-07)
- ZIP Android Studio: `InventarioFF_COMPLETO_20261207_v4.zip`, 115918 bytes; SHA-256 `667C60B70D0C014538FEE661BAF5C2CE3DAC67D914B0130790D6D415D0A466D3`.
- Se compararon los 18 `.kt` con v3 quitando comentarios `//` y líneas en blanco: los 18 conservan el mismo contenido ejecutable.
- Compilación y pruebas del proyecto: `:app:testDebugUnitTest :app:connectedDebugAndroidTest :app:assembleDebug --console=plain` — `BUILD SUCCESSFUL` en 22 s, 76 tareas; XML confirma 16 pruebas unitarias y 2 instrumentadas, 0 fallos, en `InventarioFF_Tablet` API 37.
- El ZIP tiene 52 entradas y excluye `build`, cualquier directorio `build-*`, `target`, `node_modules`, `.gradle`, `.idea`, `.git`, `.kotlin`, `EVIDENCIAS`, `ENTREGAS` y `local.properties`.
- ZIP extraído a `C:\Users\adryp\Documents\InventarioFF_ZIP_VERIFY_20261207_v4`; hash de `PantallaInventario.kt` extraído y fuente coincidente. `:app:assembleDebug` en la copia extraída: `BUILD SUCCESSFUL` en 15 s, 37 tareas ejecutadas. Advertencia no bloqueante: `libandroidx.graphics.path.so` se empaquetó sin strip.
- Reportes XML archivados en `REPORTES_XML/20261207_v4`. La terminal también mostró la advertencia no bloqueante de protobuf sobre `sun.misc.Unsafe`.





## Índice de rutas completo

Consulta el [índice central de rutas absolutas](C:/Users/adryp/OneDrive/Desktop/MOVILES/InventarioFF/ENTREGAS/INFORME_INTEGRAL/RUTAS_ARCHIVOS.md).

# Versión 3 — 6 dic. 2026 (hora Ecuador; nombres de artefacto con sello UTC 2026-12-07)
- ZIP independiente: `InventarioFF_COMPLETO_20261207_v3.zip`, 114593 bytes (88B40174628A25FBECD11C527F99D06E7AC9FA36BD4DDE4292079B8CF5D9E537).
- APK debug: `InventarioFF_debug_20261207_v3.apk`, 12571583 bytes (FA762FF1691BBF8CAD6F440204241DF4D2CB02A998AB9F5C9E8ACBA1C380D1C0).
- Incluye mejoras semánticas de accesibilidad y recursos asociados.
- Se excluyeron `build`, variantes `build-*`, `target`, `node_modules`, `.gradle`, `.idea`, `.git`, `.kotlin`, `EVIDENCIAS`, `ENTREGAS` y `local.properties`. El ZIP contiene 52 archivos y pasó la inspección de exclusiones.
- El ZIP se extrajo en `C:\Users\adryp\Documents\InventarioFF_ZIP_VERIFY_20261207_v3`. Los hashes de `strings.xml` extraído y original coinciden.
- Compilación de la copia extraída: `:app:assembleDebug` — `BUILD SUCCESSFUL` en 9 s, 37 tareas ejecutadas. Advertencia no bloqueante: `libandroidx.graphics.path.so` se empaquetó sin strip.
- Compilación y pruebas en el proyecto original: `:app:testDebugUnitTest`, `:app:connectedDebugAndroidTest`, `:app:assembleDebug` — `BUILD SUCCESSFUL` en el AVD `InventarioFF_Tablet` API 37. Advertencia no bloqueante de protobuf: usa `sun.misc.Unsafe`, método marcado para retirada futura.

