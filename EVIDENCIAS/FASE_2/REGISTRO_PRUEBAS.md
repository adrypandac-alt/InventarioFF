# Registro de pruebas manuales — Fase 2

Fecha: 6 de diciembre de 2026. Dispositivo: emulador Android Tablet, Android 17, API 37 (`emulator-5556`, estado ADB `device`). APK ejecutado: `app/build/outputs/apk/debug/app-debug.apk`.

| N.º | Prueba | Resultado esperado | Resultado obtenido | Estado | Evidencia |
|---:|---|---|---|---|---|
| 1 | Inicio y apertura | La app se abre y muestra el acceso | Se abrió InventarioFF y mostró la pantalla de inicio de sesión | APROBADA | `01_inicio_aplicacion.png`, `02_inicio_sesion.png` |
| 2 | Inicio de sesión | Credenciales válidas llevan al menú | Acceso con cuenta demo y presentación del panel principal | APROBADA | `03_menu_principal.png` |
| 3 | Navegación principal | Abrir menú, registro, listado y detalle | Se recorrieron el panel, el formulario, el listado y el detalle desde sus acciones visibles | APROBADA | `03_menu_principal.png`, `04_formulario_registro.png`, `07_listado_bienes.png`, `08_detalle_bien.png` |
| 4 | Registro | Guardar un bien y verlo en la lista/detalle | Se registró “Chaquetas”, categoría Ropa, cantidad 3, donante y observación; apareció en lista y detalle. Luego se actualizó la cantidad a 4 | APROBADA | `06_registro_bien.png`, `07_listado_bienes.png`, `08_detalle_bien.png` |
| 5 | Campos vacíos | Mostrar validaciones para campos obligatorios | Al intentar registrar vacío, nombre, categoría, cantidad y donante mostraron mensajes de validación | APROBADA | `05_validacion_campos.png` |
| 6 | Cantidad incorrecta | Rechazar cero y cantidades no positivas | Cantidad 0 fue rechazada con el mensaje “Ingresa un entero positivo entre 1 y 2147483647.” No se probaron texto ni negativos | APROBADA (caso 0) | `05_validacion_campos.png` |
| 7 | Cantidad mínima | Aceptar el valor mínimo 1 | Cantidad 1 se registró y mostró advertencia de stock bajo | APROBADA | `10_eliminacion_bien.png` |
| 8 | Búsqueda | Filtrar por nombre/categoría | La búsqueda “Chaquetas” mostró el resultado coincidente; al borrar después el registro, la lista quedó vacía | APROBADA | `07_listado_bienes.png` |
| 9 | Detalle y observaciones | Mostrar los datos guardados | El detalle mostró categoría, unidades, donante, observaciones y estado de stock | APROBADA | `08_detalle_bien.png` |
| 10 | Edición y cancelación | Cancelar conserva los datos; guardar persiste cambios | La cancelación conservó el nombre original. Guardar actualizó cantidad de 3 a 4 y cambió el estado de stock | APROBADA | `09_edicion_bien.png`, `07_listado_bienes.png` |
| 11 | Eliminación con confirmación | Pedir confirmación y eliminar al confirmar | Apareció confirmación; al aceptar, el elemento desapareció y se mostró “Bien eliminado” | APROBADA | `10_eliminacion_bien.png` |
| 12 | Atrás | Volver o salir según la pantalla | Desde el detalle se regresó al listado con “Volver al listado”; la tecla Atrás desde el menú llevó al inicio del emulador | APROBADA | `11_navegacion_atras.png` |
| 13 | Cierre de sesión | Cerrar sesión y volver al login | “Salir de la sesión” presentó el acceso sin sesión iniciada | APROBADA | `12_cierre_sesion.png` |
| 14 | Rotación y estado | La app se adapta y conserva datos/borrador | La orientación cambió y la app siguió mostrando el panel principal. No se verificó un borrador ni datos mientras había un registro sin eliminar | PENDIENTE (estado de datos) | `13_rotacion_pantalla.png` |

No se ejecutaron pruebas automatizadas ni se generó código de testing.
