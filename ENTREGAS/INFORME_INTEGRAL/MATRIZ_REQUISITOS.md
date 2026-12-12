# Matriz de requisitos

| ID | Requisito | Estado/evidencia | Nota |
|---|---|---|---|
| R1 | Login, bloqueo 30 s, menú | Implementado; tests y capturas 01–05 | Credenciales de demo |
| R2 | Estado Compose y eventos | `rememberSaveable`, ViewModel/StateFlow | No es MVI estricto |
| R3 | Alta y código FF-#### | Room y validator; pruebas | Código deriva de ID; no se ingresa manualmente |
| R4 | LazyColumn, búsqueda, filtros, resumen | Implementado; pruebas/capturas 10–15 | Capturas 35–37 muestran estado actual 5/27; 10–13 son históricas |
| R5 | Detalle/edición/borrado/Undo | Implementado; capturas 16–22,30–34; test DB | La 34 visualmente muestra restauración |
| R6 | Límites nombre 3–50, cantidad 1–9999, donante <=60 | 7 tests de validación; capturas 27–29 | Donante requerido; la referencia lo hace opcional |
| R7 | Room | Dos instrumentadas aprobadas | No es backup del AVD |
| R8 | Accesibilidad | Parcial, auditoría estática | TalkBack, WCAG medido y objetivos táctiles pendientes |
| R9 | Automatizadas | 16 unitarias + 2 instrumentadas, XML verde | No usar 22 del documento modelo |
| R10 | ZIP/APK, pares captura+código | ZIP v2 compiló al extraerse; 33 pares para capturas válidas 01–25 y 27–34; 26 inválida omitida | APK y registro en `VERIFICACION_ENTREGA.md` |
| R11 | Video/repositorio | Pendiente, sin URL verificada | No inventar enlace |


## Índice de rutas completo

Consulta el [índice central de rutas absolutas](C:/Users/adryp/OneDrive/Desktop/MOVILES/InventarioFF/ENTREGAS/INFORME_INTEGRAL/RUTAS_ARCHIVOS.md).

