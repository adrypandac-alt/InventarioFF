# Arquitectura observada

Compose (`PantallaInventario.kt`) representa estado y despacha acciones. `InventarioViewModel` publica `StateFlow<InventarioUiState>`, usa `viewModelScope` y emite Snackbars por Channel. `BienRepository` abstrae acceso; `RoomBienRepository` transforma modelos/entidades y llama `BienDao`. Room guarda `BienEntity` en `inventarioff.db`; DAO expone `Flow`.

Lectura: Room → DAO → repositorio → ViewModel → Compose. Escritura: UI → ViewModel → repositorio → DAO → Room → Flow actualizado. Es arquitectura ligera por capas/MVVM con eventos unidireccionales; no denominarla MVI estricto. No se encontró DI dedicada. Login de demostración local.

## Índice de rutas completo

Consulta el [índice central de rutas absolutas](C:/Users/adryp/OneDrive/Desktop/MOVILES/InventarioFF/ENTREGAS/INFORME_INTEGRAL/RUTAS_ARCHIVOS.md).

