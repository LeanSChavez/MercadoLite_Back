package ar.edu.unsam.algo3.dto

import ar.edu.unsam.algo3.Transportista

data class TransportistaDTO(
    val id: Int,
    val nombre: String,
    val telefono: String,
    val cobertura: List<String>,
    val activo: Boolean,
)

data class TransportistaCreateDTO(
    val nombre: String,
    val telefono: String,
    val cobertura: List<String>,
    val activo: Boolean,
)

data class TransportistasPaginadosDTO(
    val page: Int,
    val hasMore: Boolean,
    val total: Int,
    val data: List<TransportistaDTO>,
)
fun Transportista.toDTO()  = TransportistaDTO(
    id = this.id,
    nombre = this.nombre,
    telefono = this.telefono,
    cobertura = this.cobertura,
    activo = this.activo,
)