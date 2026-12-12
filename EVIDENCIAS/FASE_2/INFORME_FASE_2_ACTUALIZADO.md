# Informe actualizado — Fase 2 InventarioFF

**Fecha de ejecución:** 6 de diciembre de 2026  
**Proyecto:** `C:\Users\adryp\OneDrive\Desktop\MOVILES\InventarioFF`  
**Alcance respetado:** no se modificó código fuente, archivos Gradle, recursos, manifiesto ni configuración. Solo se generaron artefactos permitidos de compilación y archivos de evidencia bajo `EVIDENCIAS/FASE_2/`.

## A. Entorno y compilación

- `:app:assembleDebug`: **BUILD SUCCESSFUL**, 22 s, 36 tareas ejecutadas (incluido en el registro previo de la sesión).
- APK: `app/build/outputs/apk/debug/app-debug.apk`, 11,740,665 bytes, fecha 6 de diciembre de 2026 12:16 p. m.
- Instalación y apertura en el emulador Tablet API 37 verificadas. No se volvió a compilar durante las pruebas manuales.
- No se ejecutaron pruebas automatizadas.
- Los datos de entorno de Android Studio/JDK/Gradle/Kotlin proceden del inventario previo de fase; no se releyeron en esta sesión.

## B. Emulador y ejecución

- `Medium_Phone_API_37.0` permaneció `offline` (`emulator-5554`).
- Emulador funcional empleado: `InventarioFF_Tablet`, ADB `emulator-5556`, modelo virtual `sdk_gphone64_x86_64`, Android 17, API 37, estado `device`.
- InventarioFF se instaló/abrió y permaneció operativa durante el recorrido de UI. No se encontraron líneas `FATAL EXCEPTION`/`AndroidRuntime` en el tramo consultado de logcat.
- El botón Atrás del sistema desde el menú devolvió al launcher. El recorrido entre detalle y lista se efectuó mediante la acción visible “Volver al listado”.

## C. Resultados funcionales

Se inició sesión con la cuenta demo, se llegó al menú, se registró un bien con categoría, cantidad, donante y observaciones; se comprobó en lista y detalle, se buscó, se canceló una edición, se guardó un cambio y se eliminó con confirmación. Los campos obligatorios vacíos produjeron errores visibles. La cantidad 0 fue rechazada y la cantidad 1 aceptada con aviso de stock bajo. Se cerró sesión. La rotación visual del panel se comprobó, pero no la conservación de un borrador o de un registro durante la rotación; este punto queda pendiente.

El detalle por caso y la captura asociada están en [REGISTRO_PRUEBAS.md](REGISTRO_PRUEBAS.md).

## D. Errores y advertencias

- Bloqueo de emulador: el AVD Medium Phone reportó `device offline`; se continuó en el AVD Tablet que ADB reconoció como `device`.
- Advertencia funcional esperada al registrar cantidad 1: la app mostró “Advertencia: stock bajo”.
- No se observaron errores de ejecución fatales durante la sesión manual. No se corrigió ningún posible defecto del código.
- Pruebas de cantidades negativas/texto y conservación de borrador tras rotación: pendientes.

## E. Evidencias

- Capturas PNG originales guardadas en `EVIDENCIAS/FASE_2/CAPTURAS/` (13 archivos, con firmas PNG válidas; se revisaron visualmente).
- Registro detallado: `EVIDENCIAS/FASE_2/REGISTRO_PRUEBAS.md`.
- Carpeta `EVIDENCIAS/FASE_2/ERRORES/` preparada; no hay captura de error fatal porque no se observó ninguno.
- La evidencia disponible documenta las pantallas y resultados reales de la sesión en el emulador.

## F. Estado de fase

**EJECUTADO CON ERRORES / VERIFICACIONES PENDIENTES.** La app compila y se ejecuta en el emulador Tablet; `Medium_Phone_API_37.0` sigue offline y el caso de conservación de datos/borrador durante rotación no quedó comprobado. No se inicia la Fase 3.
