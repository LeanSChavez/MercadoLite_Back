package ar.edu.unsam.algo3.dto

import ar.edu.unsam.algo3.Envio
import ar.edu.unsam.algo3.EstadoEnvio
import java.time.LocalDate
data class EnvioPageObject(
    val id: Int,
    val seguimiento: String,
    val cliente: String,
    val localidad: String,
    val estado: EstadoEnvio,
    val nombreTransportista: String?,
    val fechaEstimada: LocalDate?,
)

fun Envio.toDTO() = EnvioPageObject(
    id = this.id,
    seguimiento = this.seguimiento,
    cliente = this.cliente,
    localidad = this.localidad,
    estado = this.estadoEnvio,
    nombreTransportista = this.transportista?.nombre,
    fechaEstimada = this.fechaEstimada,
)

data class EnvioDetalleDTO(
    val id: Int,
    val seguimiento: String,
    val cliente: String,
    val direccion: String,
    val localidad: String,
    val producto: String,
    val nombreTransportista: String,
    val fechaEstimada: LocalDate?,
    val estado: EstadoEnvio
)

data class CrearEnvioDTO(
    val seguimiento: String,
    val cliente: String,
    val direccion: String,
    val localidad: String,
    val producto: String,
    val nombreTransportista: String,
    val fechaEstimada: LocalDate?
)   