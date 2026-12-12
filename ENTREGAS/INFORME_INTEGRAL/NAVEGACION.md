# Navegación

Rutas halladas en `PantallaInventario.kt`: `acceso`, `menu`, `listado`, `registro`, `detalle/{idBien}`, `edicion/{idBien}`. El controlador usa `rememberNavController`. Flujo: acceso válido → menú → listado/registro → detalle → edición → listado. ID se pasa como argumento y se busca en la lista compartida. Menú expone Inicio, Inventario, Nuevo registro y Salir de sesión. Borrar abre confirmación; al aceptar se muestra snackbar con Deshacer. El botón Atrás usa la pila de Navigation Compose. Validar contexto/fecha de capturas antes de describir resultados.

## Índice de rutas completo

Consulta el [índice central de rutas absolutas](C:/Users/adryp/OneDrive/Desktop/MOVILES/InventarioFF/ENTREGAS/INFORME_INTEGRAL/RUTAS_ARCHIVOS.md).

