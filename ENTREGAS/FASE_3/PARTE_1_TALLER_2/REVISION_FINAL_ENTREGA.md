# Revisión final de entrega — Fase 3, Parte 1

**Actividad:** M1 – Actividad práctica 6, Taller 2 (parte 2): Implementación del registro de bienes con estado y navegación  
**Estudiante:** Adrián Carvajal  
**Proyecto de origen:** `C:\Users\adryp\OneDrive\Desktop\MOVILES\InventarioFF`  
**Fecha de revisión:** 6 de diciembre de 2026

## Resultado general

Los tres entregables fueron generados y revisados. El PDF contiene el informe redactado y 22 capturas originales con pies descriptivos; el DOCX es editable y el guion suma 3:00 minutos; el ZIP pasó la prueba de integridad e incluye el proyecto Android sin carpetas de compilación o caché. El código y la configuración de origen no cambiaron: los hashes SHA-256 de los 129 archivos Kotlin, Gradle, XML y configuración comparados antes y después coinciden.

**La entrega completa todavía no está lista para Canvas:** falta grabar/publicar el video y añadir su enlace real. La evidencia de edición guardada continúa parcial por la discrepancia de cantidades entre las capturas 07, 08 y 09. El paquete ZIP no se importó ni compiló nuevamente en Android Studio en esta etapa.

## Archivos generados

| Archivo | Ubicación | Verificación |
|---|---|---|
| Informe PDF | `ENTREGAS\FASE_3\PARTE_1_TALLER_2\Carvajal_Adrian_Tarea.pdf` | 15 páginas; PDF legible y renderizado para inspección visual. Contiene 22 capturas incrustadas, tabla de pruebas, conclusiones, declaración de IA y referencias APA 7. El espacio del enlace de video está identificado como pendiente. |
| Guion editable | `ENTREGAS\FASE_3\PARTE_1_TALLER_2\Guion_Video_Parte_1.docx` | Microsoft Word abrió el DOCX en solo lectura; se renderizó una copia de revisión de 2 páginas y ambas páginas se inspeccionaron. Contiene 12 escenas con narración e indicaciones MUESTRA–EXPLICA–PRUEBA, duración total 3:00. |
| Proyecto ZIP | `ENTREGAS\FASE_3\PARTE_1_TALLER_2\Carvajal_Adrian_Tarea.zip` | 40 entradas; `ZipFile.testzip()` no detectó errores; raíz única `InventarioFF/`; archivos Kotlin, Gradle, Manifest, recursos y Gradle Wrapper presentes. No contiene `build`, `build-recovery-dex`, `target`, `node_modules`, `.gradle`, `.kotlin`, `.idea`, `local.properties`, evidencias ni entregables. |
| Este informe | `ENTREGAS\FASE_3\PARTE_1_TALLER_2\REVISION_FINAL_ENTREGA.md` | Informe de verificación generado después de comprobar PDF, DOCX, ZIP y fuentes. |

## Respaldo previo

Antes de sustituir las versiones anteriores, se copiaron el PDF, DOCX y ZIP a:

`ENTREGAS\FASE_3\PARTE_1_TALLER_2\RESPALDO_ANTES_FINAL_20261206_154136`

El respaldo contiene los tres archivos que existían antes de esta actualización. No se sobrescribió un respaldo previo.

## Evidencias integradas

Se incorporaron y verificaron como PNG las siguientes 22 capturas originales:

`02_inicio_sesion.png`, `03_menu_principal.png`, `04_formulario_registro.png`, `05_validacion_campos.png`, `06_registro_bien.png`, `07_listado_bienes.png`, `08_detalle_bien.png`, `09_edicion_bien.png`, `10_eliminacion_bien.png`, `11_navegacion_atras.png`, `12_cierre_sesion.png`, `13_rotacion_pantalla.png`, `14_validacion_campos_vacios.png`, `15_cantidad_minima_aceptada.png`, `16_listado_cinco_bienes.png`, `17_listado_cinco_bienes_continuacion.png`, `18_listado_antes_rotacion.png`, `19_listado_despues_rotacion.png`, `20_borrador_edicion_sin_guardar.png`, `21_cancelacion_edicion_listado.png`, `22_confirmacion_eliminacion_temporal.png` y `23_eliminacion_temporal_completada.png`.

La captura 06 se describe correctamente como formulario preparado, aún no enviado. Las capturas 07 y 08 reflejan cantidades distintas para Chaquetas (4 y 3); por eso el PDF no afirma que el guardado de una edición esté probado de forma inequívoca. Las capturas 20 y 21 sí documentan el borrador de 99 unidades para Sillas y la cancelación con retorno a 4.

Las capturas 14 y 15 demuestran el rechazo de campos vacíos y la aceptación de cantidad 1 con advertencia de stock bajo. Las capturas 16 y 17 muestran los cinco bienes y el total de 27 unidades. Las capturas 18 y 19 mantienen visibles los totales 5/27 tras la rotación, aunque no muestran las cinco tarjetas simultáneamente después del giro. Las capturas 22 y 23 demuestran el diálogo dirigido al registro temporal y el listado posterior con los cinco bienes principales.

## Verificación del proyecto ZIP

El ZIP se construyó a partir del proyecto original en modo de solo lectura. Se excluyeron también `app/build-recovery-dex` y `.idea`, por ser salida de recuperación y configuración local del IDE. `local.properties` no se incluyó para evitar rutas locales del SDK. Se comprobó que el archivo abre, que la prueba CRC termina sin errores y que contiene, entre otros:

- `app/src/main/AndroidManifest.xml`
- `app/build.gradle.kts`
- `settings.gradle.kts`
- `gradle/libs.versions.toml`
- `gradlew` y `gradlew.bat`
- fuentes Kotlin, modelo de datos y recursos de `app/src`

El ZIP no se importó en Android Studio ni se compiló en esta preparación. La compilación exitosa disponible corresponde al registro previo de Fase 2 (`:app:assembleDebug`); no se repitió para este paquete.

## Estados frente a la consigna

| Requisito | Estado | Observación |
|---|---|---|
| Proyecto Android comprimido en ZIP, con fuentes y archivos necesarios | CUMPLIDO | Integridad verificada; 40 entradas y estructura Android presente. Importación en Android Studio pendiente. |
| Estado de Compose y eventos de interacción | CUMPLIDO | Inspección de `PantallaInventario.kt`; usa estado observable, `rememberSaveable`, `onValueChange` y acciones `onClick`. |
| Lista en memoria y LazyColumn | CUMPLIDO | Confirmado en la fuente; no es almacenamiento permanente. |
| Navigation Compose y destinos de acceso, menú, registro, listado, detalle y edición | CUMPLIDO | Confirmado en la fuente y pantallas de evidencia. El proyecto declara versión 2.9.8. |
| Cinco bienes distintos de ejemplo | CUMPLIDO | Capturas 16–17: MantasPruebaMinima 1, Arroz 12, Sillas 4, Mochilas 7 y Abrigos 3; total 27. |
| Caso erróneo de campos vacíos y cantidad cero | CUMPLIDO | Capturas 14 y 05 respectivamente. Valores negativos y texto no numérico no se probaron. |
| Cantidad mínima 1 aceptada | CUMPLIDO | Captura 15 con advertencia de stock bajo. |
| Cancelación de edición | CUMPLIDO | Capturas 20–21. |
| Edición guardada inequívocamente | PARCIAL | Capturas históricas no concuerdan en la cantidad de Chaquetas; no se presenta como aprobada. |
| Conteo/unidades tras rotación | PARCIAL | 5 bienes y 27 unidades aparecen antes y después; la vista posterior no muestra todas las tarjetas a la vez. |
| Video demostrativo, mención del estudiante y técnica muestra–explica–prueba ejecutada | PENDIENTE | El guion está preparado; la grabación y mención del estudiante deben ocurrir en el video real. |
| Enlace al video en el PDF | PENDIENTE | No se inventó ni publicó un enlace. |
| Referencias APA 7 y declaración transparente de IA | CUMPLIDO | Referencias técnicas oficiales citadas en el texto y sección propia; prompts principales y verificación declarados. |
| Repositorio remoto | NO VERIFICABLE | El proyecto no contiene directorio `.git`; no se pudo verificar URL ni se inventó una. |
| Carrera, docente y plazo actual de Canvas | NO VERIFICABLE | No identificados en la consigna consultada; revisar Canvas si el formato los exige. |

## Comprobaciones visuales y técnicas

- **PDF:** 15 páginas tamaño carta. Las 15 páginas se renderizaron a PNG y se revisaron; portada, tabla, pies y capturas se ven sin recortes ni texto fuera de página. Las imágenes del anexo mantienen proporción y corresponden a los archivos originales.
- **DOCX:** abierto con Microsoft Word en modo de solo lectura, exportado a PDF de revisión de 2 páginas y revisado visualmente. Sigue siendo editable; no se editó ni guardó desde Word.
- **ZIP:** estructura y CRC comprobados. No se afirma que haya sido importado o compilado.
- **Código original:** 129 archivos Kotlin, Gradle, XML y de configuración conservan sus hashes SHA-256 previos. No se ejecutaron pruebas automatizadas ni se alteraron datos de la aplicación.
- **Registro de Fase 2:** se contrastó con las capturas. Donde la bitácora asignaba una captura a un resultado distinto, se usó la evidencia visual y se documentó la limitación.

## Elementos que dependen del estudiante

1. Grabar y revisar el video siguiendo el DOCX, en no más de 3 minutos.
2. Decir «Hola, soy Adrián Carvajal» en el video o presentarse al inicio.
3. Publicar el video en el destino permitido por el docente y proporcionar el enlace real para incorporarlo al PDF.
4. Si se exige evidencia completa de edición guardada, repetir esa operación y registrar una captura posterior que muestre el valor realmente guardado.
5. Confirmar en Canvas el plazo y si deben completarse carrera, docente o repositorio remoto.

## Diferencia en duración del video

La consigna menciona máximos de 5 y 3 minutos. Se aplicó el límite más estricto: el DOCX agenda exactamente 3:00, que no supera ninguna de las dos indicaciones.

## Recomendación

Utiliza los tres archivos finales (PDF, DOCX y ZIP) para revisión. La entrega no debe declararse completa para Canvas hasta grabar el video y agregar su URL real. Mantén como referencia este `REVISION_FINAL_ENTREGA.md`; el `REVISION_ENTREGA.md` existente es una revisión anterior y no fue alterado.
