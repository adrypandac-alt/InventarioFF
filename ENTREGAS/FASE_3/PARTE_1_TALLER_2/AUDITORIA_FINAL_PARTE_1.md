# Auditoría final de la Parte 1 de la Fase 3

**Actividad:** M1 – Actividad práctica 6: Taller 2 (parte 2), implementación del registro de bienes con estado y navegación.  
**Proyecto auditado:** `C:\Users\adryp\OneDrive\Desktop\MOVILES\InventarioFF`  
**Entregables auditados:** `ENTREGAS\FASE_3\PARTE_1_TALLER_2`  
**Fecha:** 6 de diciembre de 2026  
**Alcance:** inspección directa, solo lectura, de la consigna, fuentes contenidas en el ZIP, PDF, DOCX, ZIP, revisión anterior, informe y registro de pruebas de Fase 2, y 13 capturas PNG. No se ejecutó la app ni se cambiaron archivos preexistentes.

## A. Resumen general

**La Parte 1 no está lista para subir como entrega final a Canvas.** La estructura del proyecto y las características técnicas principales están presentes en el ZIP. El PDF y el guion tienen contenido real y las duraciones/archivos son correctos. Sin embargo, faltan evidencias de varios requisitos de la actividad y hay una discrepancia material entre una imagen y lo que afirma el PDF; la bitácora de Fase 2 también atribuye resultados a capturas cuyo contenido actual no los demuestra.

Hallazgo prioritario: `06_registro_bien.png` muestra un formulario todavía abierto con `PruebaCantidad`, categoría Ropa y cantidad `1`; no muestra “Chaquetas” ni un registro guardado. El pie del PDF la describe como “Chaquetas”, cantidad 3, y la tabla la usa junto a las capturas 07 y 08 para respaldar el registro normal. Por tanto, esa atribución del PDF es incorrecta. Además, `05_validacion_campos.png` muestra el rechazo de cantidad 0 con otros campos llenos, y `10_eliminacion_bien.png` muestra el mensaje posterior “Bien eliminado”. La bitácora de Fase 2, que atribuye a esas imágenes respectivamente campos vacíos y la aceptación de cantidad 1, no coincide con los PNG revisados. No tomo esos casos como aprobados solo por aparecer en el registro escrito.

Conteo de los 20 requisitos de la sección B: **10 CUMPLIDO, 7 PARCIAL, 2 PENDIENTE y 1 NO VERIFICABLE**. Para expresar avance sin equiparar un requisito parcial a uno completo: **50 % plenamente cumplido**; asignando medio crédito a cada parcial, el indicador sería **67,5 %**. El porcentaje ponderado es orientativo, no una calificación del docente.

## B. Tabla de cumplimiento

| Requisito | Estado | Evidencia encontrada | Qué falta |
| --------- | ------ | -------------------- | --------- |
| 1. Proyecto Android comprimido en ZIP | CUMPLIDO. | `Carvajal_Adrian_Tarea.zip` existe, contiene una raíz `InventarioFF/`, 49 entradas y pasa `ZipFile.testzip()` sin errores. Incluye módulo `app`, fuentes, Manifest, archivos Gradle, catálogo y Gradle Wrapper. | Ninguna para el empaquetado básico. |
| 2. Código comentado y nombres significativos | PARCIAL. | Se revisaron los siete `.kt` del ZIP. El código de actividad, modelo, validaciones y pantalla contiene comentarios explicativos; nombres como `PantallaInventario`, `validarBien`, `ListadoBienes`, `bienActual` y `cantidadTexto` son descriptivos. Hay archivos de tema con comentarios de plantilla en inglés y partes sin comentarios propios; no todo el código está documentado de forma uniforme. | Si el docente exige comentar todo el código o una convención concreta, falta cotejar esa rúbrica específica. No modificar sin autorización. |
| 3. Estado mediante remember/mutableStateOf o ViewModel | CUMPLIDO. | `PantallaInventario.kt` usa `rememberSaveable`, `mutableStateOf`, `mutableStateListOf` y un `listSaver` para la lista de `Bien`; los campos del formulario también guardan estado. | Ninguna para demostrar la implementación en código. La restauración en ejecución tras rotación sí queda pendiente en el requisito 10. |
| 4. Eventos `onClick` y `onValueChange` | CUMPLIDO. | Las fuentes inspeccionadas conectan campos y acciones a callbacks de actualización, envío, búsqueda, navegación, edición y eliminación. | Ninguna para existencia e integración en el código. |
| 5. Registro en una lista en memoria | CUMPLIDO. | El alta agrega modelos `Bien` a una lista de estado compartida; el PDF explica que el inventario no es una base de datos. | Ninguna para el requisito técnico. La cantidad de ejemplos requerida se evalúa en el requisito 9. |
| 6. Listado mediante `LazyColumn` | CUMPLIDO. | `ListadoBienes` implementa `LazyColumn` e `items(resultados, key = { it.id })`; la captura 07 muestra una tarjeta en el listado. | Una evidencia del listado con cinco registros se requiere por separado en el requisito 9. |
| 7. Navigation Compose | CUMPLIDO. | El ZIP contiene `NavHost`, `rememberNavController`, destinos y rutas de detalle/edición con ID. El catálogo declara Navigation Compose 2.9.8 y el informe de Fase 2 registra una compilación exitosa. | Ninguna para presencia en el código. No se repitió compilación durante esta auditoría. |
| 8. Flujo entre acceso, menú, registro y listado | CUMPLIDO. | El código define esas rutas y acciones; las capturas 02–04 y 07–08 documentan pantallas del recorrido. | La captura 11 solo muestra el launcher después de Atrás; no demuestra por sí sola la pila de navegación interna. |
| 9. Al menos cinco bienes distintos de ejemplo | PENDIENTE. | La captura 07 muestra un único bien en el resultado/listado. La 06 es un formulario sin enviar, no un alta guardada. No hay una captura con cinco tarjetas ni evidencia equivalente en la carpeta. | Registrar cinco bienes distintos y fotografiar el contador/lista completa; si no caben, agregar una captura de continuación. |
| 10. Tres casos mínimos: normal, límite y erróneo | PARCIAL. | Normal: lista/detalle muestran “Chaquetas”. Erróneo: la captura 05 muestra que 0 se rechaza. Límite: la captura 06 solo muestra el valor 1 escrito antes de pulsar Registrar; no prueba aceptación. | Repetir/documentar el caso límite guardado con cantidad 1. Corregir la referencia equivocada a la captura 06 en una futura versión autorizada del PDF. |
| 11. Tabla con resultados de pruebas | PARCIAL. | El PDF tiene tabla de casos; registra estados parciales y pendientes para rotación y cinco bienes. | La fila de registro normal cita la captura 06, pero esa imagen no coincide con el bien descrito. La fila de cantidad mínima cita una captura de eliminación. Hace falta corregir esas referencias y mantener solo resultados acreditados. |
| 12. Video demostrativo | PENDIENTE. | No se encontró archivo de video ni URL en la entrega. El PDF dice que está pendiente y deja una indicación para añadir el enlace. | Grabar, revisar y publicar el video en la plataforma permitida por el docente e insertar la URL real. |
| 13. Técnica muestra–explica–prueba | PARCIAL. | El DOCX separa por escena lo que se muestra y la narración; agenda acceso, estado, alta, lista, edición, navegación y pruebas. | La técnica aún no se ha ejecutado en un video. Completar las pruebas pendientes antes de narrar sus resultados. |
| 14. Presentación o mención del nombre del estudiante | PARCIAL. | El guion incluye la frase “Hola, soy Adrián Carvajal”. | La frase está solo en el guion; debe decirse en el video real o aparecer el estudiante al inicio. |
| 15. PDF con portada, enlace, tabla y capturas | PARCIAL. | PDF de siete páginas con portada, tabla y 12 capturas integradas (02–13). Incluye un apartado de enlace de video. | No hay URL real; debe corregirse la atribución de la imagen 06. Las capturas están reducidas en la galería; se recomienda que la nueva evidencia clave sea más grande o se adjunte también como PNG original. |
| 16. Referencias APA 7 | PARCIAL. | Hay cinco entradas con autores institucionales, fechas/títulos y URL. | No se observan citas autor–fecha junto a las afirmaciones técnicas; la lista no comienza en página nueva, no usa sangría francesa ni doble espacio, y el encabezado no está centrado. La guía APA oficial indica correspondencia entre citas y referencias y sangría francesa de 0,5 pulgadas ([citas en el texto](https://apastyle.apa.org/style-grammar-guidelines/citations), [formato de párrafos y referencias](https://apastyle.apa.org/style-grammar-guidelines/paper-format/paragraph-format)). |
| 17. Declaración de IA: herramienta, prompts y verificación | CUMPLIDO. | El PDF nombra ChatGPT/Codex, describe el uso, resume tres prompts principales y enumera verificaciones; declara que no se modificó código. | Ninguna para los puntos pedidos en esta consigna. |
| 18. Nombre correcto de archivos | CUMPLIDO. | Existen `Carvajal_Adrian_Tarea.pdf`, `Guion_Video_Parte_1.docx` y `Carvajal_Adrian_Tarea.zip`, con los nombres requeridos. | Ninguna. |
| 19. ZIP sin `build`, `target` ni `node_modules` | CUMPLIDO. | La lista de entradas del ZIP no contiene componentes de ruta llamados `build`, `target` ni `node_modules`; tampoco incluye `.gradle`, `.kotlin`, `EVIDENCIAS` ni `ENTREGAS`. | Ninguna para las exclusiones indicadas. |
| 20. ZIP abre en Android Studio | NO VERIFICABLE. | El archivo se abre como ZIP íntegro y contiene `settings.gradle.kts`, `app/build.gradle.kts`, Manifest, wrapper JAR/properties y fuentes. | No se abrió esta copia en Android Studio ni se sincronizó durante la auditoría. La comprobación estructural no garantiza por sí sola que Studio termine de importar/sincronizar. |

**Duraciones contradictorias:** la consigna indica tanto máximo 5 minutos como máximo 3 minutos. El DOCX suma escenas de 0:00 a 3:00, así que usa el límite preventivo de 3 minutos.

**Repositorio:** no se encontró un directorio `.git` en el proyecto ni metadatos de repositorio dentro del ZIP; no hay una URL local verificable. Estado del enlace remoto: **NO VERIFICABLE**. No se inventó ni creó un enlace.

## C. Archivos

### `Carvajal_Adrian_Tarea.pdf`

Abre y es legible; tiene 7 páginas y contiene portada, desarrollo, tabla, capturas, conclusiones, declaración de IA y referencias. El apartado del video es un marcador pendiente, no un enlace. La integración de capturas es real, pero la descripción de `06_registro_bien.png` no coincide con la imagen, lo que afecta a la tabla y al relato del caso normal. El formato de referencias requiere ajuste para acercarse a APA 7.

### `Guion_Video_Parte_1.docx`

Abre en Microsoft Word, es editable y tiene dos páginas. Las diez escenas llevan tiempos y terminan en 3:00. Distingue “Mostrar” y “Narración”, menciona al estudiante y cubre estado, eventos, alta, LazyColumn, navegación y pruebas. Debe utilizarse después de verificar los casos pendientes: incluye narración para cinco ejemplos y para aceptación de 1, pero esos resultados aún no están acreditados en las capturas actuales. La escena de rotación ya advierte narrar conservación solo si se comprueba.

### `Carvajal_Adrian_Tarea.zip`

Pasa verificación de integridad, contiene 49 entradas y las fuentes/configuraciones esenciales de Android Studio. No incluye las carpetas solicitadas como excluidas. `local.properties` no está incluido —es local a cada equipo—, así que Android Studio podría solicitar/reconstruir la ruta del SDK. La copia no fue abierta en Android Studio durante esta auditoría; por eso ese punto permanece NO VERIFICABLE.

### `REVISION_ENTREGA.md`

Existe y no se modificó. Sirve como checklist previo, pero sus conclusiones sobre la captura 06 deben leerse junto con este hallazgo: aunque la revisión anterior describe 06 como imagen de Chaquetas cantidad 3, el PNG actual muestra `PruebaCantidad`, cantidad 1 en formulario aún no enviado. Esta auditoría tiene prioridad porque inspeccionó directamente la imagen.

## Revisión visual de cada captura

| Archivo | Qué muestra y requisito relacionado | ¿Suficiente? | ¿Incluida en PDF? |
|---|---|---|---|
| `01_inicio_aplicacion.png` | Pantalla de acceso vacía; inicio/interfaz. Visualmente es duplicado de 02. | Solo interfaz, no prueba ingreso. | No; se incluyó 02 como representante. |
| `02_inicio_sesion.png` | Pantalla de acceso vacía. | Solo interfaz; no se ven credenciales ni el resultado del toque. | Sí, página 4. |
| `03_menu_principal.png` | Menú con accesos a inventario, registro, consulta y salida. | Sí para existencia del menú; el flujo se complementa con código y registro manual. | Sí, página 4. |
| `04_formulario_registro.png` | Formulario nuevo vacío antes de enviar. | Sí para mostrar formulario, no para demostrar errores al enviarlo vacío. | Sí, página 5. |
| `05_validacion_campos.png` | `PruebaCantidad`, categoría Ropa, cantidad 0, donante diligenciado y error de entero positivo. | Sí para rechazo de 0; no para campos vacíos. | Sí, página 5, con pie que correctamente indica el caso cero. |
| `06_registro_bien.png` | Formulario nuevo aún sin guardar; nombre `PruebaCantidad`, categoría Ropa y cantidad 1. | No prueba bien guardado ni cantidad mínima aceptada. | Sí, página 5, pero el pie del PDF dice Chaquetas, cantidad 3: **no coincide**. |
| `07_listado_bienes.png` | Lista/búsqueda de Chaquetas; contador de un bien, cantidad 4. | Sí para una coincidencia de búsqueda y una tarjeta; no para cinco bienes. | Sí, página 5. |
| `08_detalle_bien.png` | Detalle de Chaquetas, con categoría, cantidad, donante, observaciones y estado. | Sí para consultar el detalle de un bien. | Sí, página 5. |
| `09_edicion_bien.png` | Formulario de edición de Chaquetas con cantidad 4. | Demuestra la pantalla de edición, no por sí sola el guardado o cancelación. | Sí, página 5. |
| `10_eliminacion_bien.png` | Lista vacía detrás del aviso “Bien eliminado”. | Sí para resultado posterior a eliminación; no muestra diálogo previo ni aceptación de cantidad 1. | Sí, página 5. |
| `11_navegacion_atras.png` | Launcher Android, ya fuera de la app. | Apoya la salida al launcher tras Atrás según bitácora; no demuestra Atrás entre destinos internos. | Sí, página 5. |
| `12_cierre_sesion.png` | Pantalla de acceso después del cierre según registro de Fase 2. | La captura sola no distingue logout del acceso inicial; es apoyo, no evidencia autónoma de la acción. | Sí, página 6. |
| `13_rotacion_pantalla.png` | Menú visible en orientación vertical, distinta de varias capturas apaisadas. | Sí para UI visible en orientación diferente; no prueba conservación de inventario/borrador sin par antes/después. | Sí, página 6. |

El PDF integra 12 capturas (02–13); 01 no se incluyó porque repite visualmente la pantalla de acceso. Las imágenes son PNG reales, pero no todas acreditan por sí solas el evento asociado al nombre del archivo. Los pies deben describir el contenido visible, no solo el nombre histórico.
## D. Pruebas

No se ejecutaron pruebas nuevas, no se inició el emulador y no se alteraron datos. La revisión usa el registro de Fase 2 y lo contrasta con los PNG actuales.

| Prueba | Evidencia directa actual | Diagnóstico de auditoría |
|---|---|---|
| Compilación `:app:assembleDebug` | Informe de Fase 2: BUILD SUCCESSFUL, 22 s, 36 tareas; APK registrado con fecha 6-12-2026. | Resultado documentado y verificable en el informe; no se recompiló en esta auditoría. |
| Inicio/apertura | 01 y 02 muestran la pantalla de acceso; son visualmente duplicadas. | Evidencia de interfaz. La imagen no contiene el ingreso de credenciales ni por sí sola prueba autenticación. |
| Acceso y menú | 03 muestra el menú; 12 vuelve a mostrar acceso. | Coherente con entrada/salida descritas en el registro; las imágenes aisladas no muestran la acción que las precedió. |
| Registro normal de Chaquetas | 07 muestra Chaquetas en lista con cantidad 4; 08 muestra su detalle con cantidad 3; 09 muestra el formulario de edición con cantidad 4. | Las capturas sostienen existencia/consulta y estados de edición, pero la secuencia de cantidades no está anotada junto a cada imagen. 06 no es la captura del alta de Chaquetas que el PDF afirma. Corregir esa referencia. |
| Campos vacíos | La bitácora dice que se probaron; 05 actual tiene `PruebaCantidad`, categoría Ropa, cantidad 0 y donante. | No hay PNG actual que demuestre envío con todos los obligatorios vacíos. La anotación de la bitácora no basta como prueba visual. |
| Cantidad 0 | 05 muestra cantidad 0 y el error de entero positivo entre 1 y 2147483647. | Demostrada visualmente. |
| Cantidad mínima 1 | 06 muestra `PruebaCantidad`, Ropa, cantidad 1 y donante, con el formulario todavía en pantalla y botón Registrar disponible. | Solo demuestra el valor preparado, no el guardado ni la advertencia. La imagen 10 es la alerta “Bien eliminado”, no el caso mínimo. Aceptación queda sin demostrar en evidencia directa. |
| Búsqueda | 07 tiene texto de búsqueda “Chaquetas” y un resultado. | Demostrada visualmente para una coincidencia. |
| Detalle/observaciones | 08 muestra detalle, donante, observaciones y estado. | Demostrada visualmente para ese registro. |
| Edición | 09 muestra el formulario de edición; 07 lista cantidad 4. | Hay indicios visuales del antes/después, y el registro indica guardado. No hay una captura posterior que por sí sola muestre el resultado del botón Guardar con esa transición. |
| Cancelación de edición | Solo aparece en el registro escrito. | No hay captura posterior que pruebe que los cambios descartados no alteraron el bien. |
| Eliminación | 10 muestra listado vacío y el mensaje “Bien eliminado”. | Demuestra resultado posterior. No muestra el diálogo previo de confirmación antes de aceptar. |
| Atrás | 11 muestra el launcher del emulador. | Compatible con volver al launcher desde el menú según el registro; no demuestra la navegación hacia atrás entre destinos internos. |
| Rotación | 13 muestra el menú en orientación vertical; no hay pareja antes/después con inventario. | Demuestra una pantalla visible en otra orientación, no conservación de bienes ni borrador. |
| Cinco bienes | 07 indica un registro; no se encontró otra captura de lista múltiple. | Pendiente. |
| Cantidad negativa/texto | No aparecen en las capturas ni en el registro como probadas. | No verificadas; no forman parte de los tres mínimos si se cubre el caso erróneo con cero, pero no deben afirmarse. |

La bitácora de Fase 2 informa 13 casos aprobados y uno pendiente; la inspección visual cambia la valoración probatoria de campos vacíos y mínimo 1. La auditoría no llama “aprobados” a esos dos casos en ausencia de una captura que los muestre.

## E. Capturas faltantes

Guárdalas como PNG originales en `EVIDENCIAS\FASE_2\CAPTURAS`. No reutilices ni renombres una captura anterior para simular una prueba distinta.

1. **`14_validacion_campos_vacios.png`**: abre el formulario Nuevo registro, deja sin completar nombre, categoría, cantidad y donante; pulsa **Registrar**. Fotografía la pantalla con los cuatro mensajes visibles y sin que se haya agregado un bien.
2. **`15_cantidad_minima_aceptada.png`**: completa nombre, categoría y donante válidos, escribe `1` y pulsa **Registrar**. Fotografía el resultado después del envío: nombre del bien guardado, cantidad 1 y advertencia de stock bajo si la interfaz la muestra. La imagen actual 06 es anterior a pulsar Registrar.
3. **`16_listado_cinco_bienes.png`**: registra cinco nombres distintos y abre el inventario. La captura debe dejar ver el contador de cinco y las cinco tarjetas/nombres. Si no caben, guarda **`17_listado_cinco_bienes_continuacion.png`** tras desplazarte a los elementos restantes, conservando visible el mismo listado.
4. **`18_listado_antes_rotacion.png`** y **`19_listado_despues_rotacion.png`**: con los cinco bienes visibles/registrados, captura la lista, rota el emulador, espera a que se redibuje y captura otra vez. El contador y los mismos bienes deben seguir presentes. Si no se conservan, registra el resultado real como fallo y no afirmes conservación.
5. **`20_confirmacion_eliminacion_antes.png`**: con un registro de prueba en el listado, pulsa Eliminar y captura el diálogo que solicita confirmación antes de elegir. Luego confirma la eliminación y comprueba el resultado actual; la captura 10 ya representa el mensaje posterior, pero no el diálogo previo.
6. **`21_cancelacion_edicion_resultado.png`** (recomendable para sostener la fila de cancelación): cambia temporalmente un campo, pulsa Cancelar y captura la tarjeta/detalle que muestre que el valor original sigue igual.

Para capturas y datos de prueba, utiliza una sesión de demostración y evita alterar registros que necesites conservar. No inicié estas acciones porque solicitaste no ejecutar pruebas que puedan cambiar datos sin consultarte.

## F. Acciones que debes realizar personalmente

1. Repetir en el emulador los tres casos requeridos con evidencia: alta normal, límite `1` guardado y caso erróneo (cero ya tiene una captura válida; campos vacíos todavía no).
2. Registrar cinco bienes distintos y guardar las capturas 16/17 que prueben el contador y las tarjetas.
3. Hacer la comparación antes/después de rotar con el listado de cinco. Si se pierden datos, conservar captura del resultado real y no decir que se mantienen.
4. Grabar el video de máximo 3 minutos: presentarte o decir “Adrián Carvajal”; mostrar cada acción, explicar estado/eventos/navegación y probar normal, límite y error. No narrar cinco registros, aceptación de 1 ni conservación tras rotación hasta haberlos visto funcionar.
5. Subir el video y proporcionar la URL verdadera. El DOCX y el PDF no contienen un video o enlace válido hoy.
6. Revisar en Canvas el formato de entrega y fecha límite. Carrera/docente no aparecen en los archivos consultados; completar esos datos solo si la plataforma/profesor los requiere.

## G. Acciones que puede realizar Codex

**Después de que proporciones las evidencias y autorices actualizar documentos**, Codex puede:

- cotejar cada PNG recibido contra el caso descrito y registrar APROBADA/FALLIDA/PENDIENTE sin inferir resultados;
- corregir el pie y las referencias de captura en el PDF, incluyendo la discrepancia de 06 y la tabla;
- mejorar la forma APA 7: citas autor–fecha en el texto cuando corresponda, lista en página nueva y sangría francesa, manteniendo las fuentes reales;
- incorporar las capturas verificadas, insertar el enlace de video que tú proporciones y volver a revisar PDF/DOCX;
- volver a verificar integridad y estructura del ZIP, sin cambiar sus fuentes.

No queda autorizado en esta auditoría editar el código, reconstruir la app, cambiar dependencias, abrir/sincronizar el proyecto original ni reemplazar PDF/DOCX/ZIP existentes. Esta respuesta no aplica ninguno de esos cambios.

## H. Veredicto

**Recomendación: esperar; no subir la entrega como final todavía.** La arquitectura y los mecanismos requeridos están en el proyecto, y el ZIP es íntegro. Aún no está acreditado el recorrido con cinco bienes, el caso límite guardado, los campos vacíos y la conservación durante rotación; no existe video/enlace; y el PDF contiene una identificación de captura incorrecta. APA 7 también necesita revisión de formato.

De los 20 requisitos: 10 están CUMPLIDOS, 7 PARCIALES, 2 PENDIENTES y 1 NO VERIFICABLE. El porcentaje plenamente cumplido es 10/20 = **50 %**. El indicador informativo con medio crédito por parcial es (10 + 7×0,5)/20 = **67,5 %**. Ninguna de esas cifras reemplaza una calificación docente. El vínculo al repositorio sigue NO VERIFICABLE; no se creó ni inventó uno.

El siguiente bloqueo concreto para cerrar la revisión son las capturas 14–19; para que la evidencia de eliminación/cancelación sea más sólida, también se recomiendan 20–21. Tras recibirlas, y el enlace real del video cuando exista, puede actualizarse la entrega bajo autorización. No se inició otra parte.

