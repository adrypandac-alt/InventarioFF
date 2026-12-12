package com.example.inventarioff.data

// Autor: Adrian Carvajal
// Fecha de revisión: 06/12/2026
// Aplicación: InventarioFF
// Descripción: Repositorio que conecta el ViewModel con la base Room.

import com.example.inventarioff.data.local.BienDao
import com.example.inventarioff.data.local.BienEntity
import com.example.inventarioff.domain.model.Bien
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

interface BienRepository {
    fun observarBienes(): Flow<List<Bien>>
    suspend fun registrar(bien: Bien): Bien
    suspend fun actualizar(bien: Bien): Boolean
    suspend fun eliminar(id: Int): Bien?
    suspend fun restaurar(bien: Bien)
}

class RoomBienRepository(private val dao: BienDao) : BienRepository {
    override fun observarBienes(): Flow<List<Bien>> =
        dao.observarTodos().map { bienes -> bienes.map(BienEntity::aModelo) }

    override suspend fun registrar(bien: Bien): Bien {
        val id = dao.insertar(BienEntity.desdeModelo(bien.copy(id = 0))).toInt()
        return bien.copy(id = id, codigo = com.example.inventarioff.data.local.formatoCodigoBien(id))
    }

    override suspend fun actualizar(bien: Bien): Boolean =
        dao.actualizar(BienEntity.desdeModelo(bien)) == 1

    override suspend fun eliminar(id: Int): Bien? {
        val entidad = dao.obtenerPorId(id) ?: return null
        return entidad.aModelo().takeIf { dao.eliminar(entidad) == 1 }
    }

    override suspend fun restaurar(bien: Bien) {
        dao.restaurar(BienEntity.desdeModelo(bien))
    }
}
