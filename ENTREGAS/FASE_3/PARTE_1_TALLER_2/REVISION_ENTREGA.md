# Revisión de entrega — Fase 3, Parte 1

**Proyecto:** InventarioFF  
**Actividad:** M1 · Actividad práctica 6 · Taller 2 (parte 2)  
**Fecha de revisión:** 6 de diciembre de 2026  
**Estado global:** PARCIAL — borrador revisable; faltan evidencias para cerrar los resultados.

## Archivos preparados

- `Carvajal_Adrian_Tarea.pdf`: informe redactado con portada, introducción, objetivos, alcance, funcionamiento, estado, eventos, validación, listado, navegación, resultados, tabla de pruebas, capturas integradas, conclusiones, referencias APA 7 y declaración de uso de IA. El PDF tiene 7 páginas. Es un borrador porque indica explícitamente las brechas de evidencia.
- `Guion_Video_Parte_1.docx`: documento editable, dos páginas, con narración e indicaciones para Android Studio y el emulador. Sus diez escenas terminan en 3:00, dentro del máximo solicitado.
- `Carvajal_Adrian_Tarea.zip`: copia independiente con carpeta raíz `InventarioFF/` y 49 archivos.

## Comprobaciones realizadas

| Requisito | Estado | Resultado comprobable |
|---|---|---|
| PDF completo y redactado | CUMPLIDO | 7 páginas; incluye las secciones solicitadas y capturas insertadas. |
| DOCX editable y guion de hasta 3 minutos | CUMPLIDO | DOCX abre con Word; 10 escenas, duración planificada 3:00. |
| ZIP independiente abre correctamente | CUMPLIDO | `testzip()` no encontró daños; 49 entradas. |
| ZIP contiene los archivos Android necesarios | CUMPLIDO | Incluye módulo app, Manifest, Gradle, catálogo de versiones y wrapper. |
| ZIP excluye build, target, node_modules y cachés | CUMPLIDO | No aparecen esas rutas en las 49 entradas. También excluye `local.properties`, estado de sesión de Android Studio, `EVIDENCIAS` y `ENTREGAS`. |
| Proyecto original sin cambios de código/configuración | CUMPLIDO | Solo se leyeron fuentes y ajustes. Los tres archivos de entrega y este documento se guardaron bajo `ENTREGAS/FASE_3/PARTE_1_TALLER_2/`; no se editaron fuentes, recursos ni configuración del proyecto. |
| Inspección visual del PDF y DOCX | CUMPLIDO | PDF renderizado a imágenes para revisar las siete páginas; DOCX abierto y exportado por Microsoft Word para revisar las dos páginas. |
| Compilación y apertura | CUMPLIDO | Se incorporan resultados registrados de Fase 2: `:app:assembleDebug` exitoso en 22 s, APK de 11 740 665 bytes, app abierta en emulador tablet Android 17/API 37. El AVD Medium Phone reportó `device offline`. |
| Registro normal, búsqueda, detalle, edición, cancelación, eliminación y acceso | PARCIAL | Hay resultados registrados y capturas asociadas. Revisar las notas del informe para los límites de cada imagen. |
| Captura de validación de cantidad cero | CUMPLIDO | `05_validacion_campos.png` muestra cantidad 0 y el mensaje de entero positivo entre 1 y 2147483647. |
| Captura de eliminación confirmada | CUMPLIDO | `10_eliminacion_bien.png` muestra confirmación/resultado “Bien eliminado”; no demuestra cantidad mínima. |
| Campos requeridos vacíos | PENDIENTE | La captura 05 actual no es un formulario vacío; corresponde al rechazo de cantidad cero. |
| Cantidad mínima 1 aceptada | PENDIENTE | La imagen 10 actual corresponde a eliminación; no demuestra aceptar uno ni la advertencia de stock bajo. |
| Cinco bienes distintos en el listado | PENDIENTE | Los registros documentados durante la ejecución fueron menos de cinco; no se afirma el requisito como probado. |
| Conservación del listado al rotar | PENDIENTE | `13_rotacion_pantalla.png` muestra el diseño en orientación horizontal, pero no compara los datos antes/después de rotar. |
| Video grabado y enlace | PENDIENTE | No se grabó ni publicó video; el PDF reserva un apartado para agregar el enlace verdadero. |
| Repositorio remoto | NO VERIFICABLE | El proyecto no contiene metadatos Git ni remoto verificable; no se inventó un enlace. |
| Docente, carrera y fecha de entrega del curso | NO VERIFICABLE | La consigna recibida no proporciona esos datos. Revisar Canvas para el plazo vigente. |

## Capturas adicionales necesarias

Guarda las imágenes PNG originales en `EVIDENCIAS/FASE_2/CAPTURAS/` y comparte esa carpeta o los archivos para actualizar el informe:

1. **`14_validacion_campos_vacios.png`** — Pantalla: formulario “Nuevo registro”. Acción: deja vacíos todos los campos obligatorios y pulsa **Registrar**. Resultado que debe verse: los errores de nombre, categoría, cantidad y donante; no debe añadirse un bien.
2. **`15_cantidad_minima_aceptada.png`** — Pantalla: formulario “Nuevo registro”. Acción: completa nombre, categoría y donante válidos, escribe cantidad `1` y pulsa **Registrar**. Resultado que debe verse: el bien registrado con cantidad 1 y la advertencia de stock bajo, si la interfaz la presenta.
3. **`16_listado_cinco_bienes.png`** — Pantalla: listado. Acción: registra cinco bienes distintos y abre el listado. Resultado que debe verse: cinco registros y sus nombres. Si no caben juntos en la pantalla, toma además **`17_listado_cinco_bienes_continuacion.png`** después de desplazarte hasta los restantes; conserva la misma sesión y lista.
4. **`18_listado_antes_rotacion.png`** y **`19_listado_despues_rotacion.png`** — Pantalla: listado con esos cinco bienes. Acción: toma la primera captura, rota el emulador, espera a que la interfaz se estabilice y toma la segunda. Resultado que debe verse: el mismo listado antes y después, con los datos conservados.

No se reutilizarán las capturas existentes para representar estas pruebas: algunas imágenes actuales reemplazaron capturas anteriores y su contenido ya no coincide con el nombre histórico.

## Diferencia de duración en la consigna

El material oficial menciona límites de video de 3 y 5 minutos en apartados distintos. El guion se limita a 3:00, que satisface ambos límites.

## Criterio para completar la entrega

Cuando se reciban las capturas pendientes, se actualizarán el PDF y esta revisión con los resultados realmente demostrados. El guion y ZIP ya se pueden revisar. El informe no debe tratarse como final hasta incorporar o marcar de forma aceptada las evidencias pendientes, y el enlace del video seguirá pendiente hasta que exista una publicación real.
