# Modelo de datos

`BienEntity`: `id:Int` autogenerado PK; `nombre:String`; `categoria:String`; `cantidad:Int`; `estado:String`; `donante:String`; `observaciones:String`. Room `inventarioff.db`, versión 1, tabla `bienes`. El código `FF-${id.padStart(4,'0')}` se deriva al convertir entidad a modelo; no existe como campo editable. DAO lista por ID descendente y ofrece obtener/insertar/actualizar/eliminar/restaurar. Reconstruir la base puede cambiar IDs/códigos. La prueba Undo restaura el ID; no implica backup de archivos.

## Índice de rutas completo

Consulta el [índice central de rutas absolutas](C:/Users/adryp/OneDrive/Desktop/MOVILES/InventarioFF/ENTREGAS/INFORME_INTEGRAL/RUTAS_ARCHIVOS.md).

