package com.example.inventarioff.repositorios

// Autor: Adrián Carvajal
// Fecha: 12/12/2026
// Aplicación: InventarioFF
// Descripción: Contrato genérico para las tablas de catálogo.

import kotlinx.coroutines.flow.Flow

// IMPORTANTE: interfaz genérica. Cualquier tabla puede listar, guardar y eliminar con los mismos métodos.
interface Repositorio<T> {
    fun listar(): Flow<List<T>>
    suspend fun guardar(registro: T)
    suspend fun eliminar(registro: T)
}

// IMPORTANTE: implementación genérica que delega cada operación en la función que recibe.
class RepositorioTabla<T>(
    private val fuenteListado: () -> Flow<List<T>>,
    private val accionGuardar: suspend (T) -> Unit,
    private val accionEliminar: suspend (T) -> Unit,
) : Repositorio<T> {
    override fun listar(): Flow<List<T>> = fuenteListado()

    override suspend fun guardar(registro: T) = accionGuardar(registro)

    override suspend fun eliminar(registro: T) = accionEliminar(registro)
}
