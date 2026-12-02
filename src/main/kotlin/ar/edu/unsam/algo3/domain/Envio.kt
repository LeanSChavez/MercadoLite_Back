package ar.edu.unsam.algo3

import ar.edu.unsam.algo3.domain.Pedido
import ar.edu.unsam.algo3.dto.CrearEnvioDTO
import ar.edu.unsam.algo3.service.BusinessException
import ar.edu.unsam.algo3.repository.Entidad
import jakarta.validation.constraints.Null
import java.time.LocalDate
import java.time.LocalDateTime

class Envio(
    val pedido: Pedido,
    var transportista: Transportista? = null,
    var fechaEstimada: LocalDate? = null,
    var fechaEntrega: LocalDate? = null,
    override var id: Int = 0
) : Entidad {

    val seguimiento: String
        get() = pedido.nroSeguimiento

    val cliente: String
        get() = pedido.cliente

    val direccion: String
        get() = pedido.direccion

    val localidad: String
        get() = pedido.localidad

    val estadoEnvio: EstadoEnvio
        get() = when {
            fechaEntrega != null -> EstadoEnvio.ENTREGADO
            fechaEstimada != null && LocalDate.now().isAfter(fechaEstimada) -> EstadoEnvio.DEMORADO
            else -> EstadoEnvio.EN_CAMINO
        }

    fun validarDatos(dto: CrearEnvioDTO) {
        if (listOf(dto.seguimiento, dto.cliente, dto.direccion, dto.localidad,
                dto.producto, dto.nombreTransportista).any { it.isBlank() })
            throw BusinessException("Todos los campos son obligatorios.")
        if (dto.fechaEstimada == null)
            throw BusinessException("La fecha estimada es obligatoria.")
        if (dto.seguimiento.trim() != seguimiento || dto.cliente.trim() != cliente)
            throw BusinessException("No se pueden modificar el seguimiento ni el cliente.")
    }

    fun actualizar(dto: CrearEnvioDTO, nuevoTransportista: Transportista) {
        if (estadoEnvio == EstadoEnvio.ENTREGADO)
            throw BusinessException("No se puede editar un envío entregado.")
        validarDatos(dto)
        transportista = nuevoTransportista
        fechaEstimada = dto.fechaEstimada
        pedido.producto = dto.producto.trim()
        pedido.direccion = dto.direccion.trim()
        pedido.localidad = dto.localidad.trim()
    }

    fun entregar() {
        this.fechaEntrega = LocalDate.now()
    }

    fun enCamino(): Boolean = this.estadoEnvio == EstadoEnvio.EN_CAMINO

    fun entregadoHoy(): Boolean {
        val hoy = LocalDate.now()
        return this.estadoEnvio == EstadoEnvio.ENTREGADO &&  this.fechaEntrega == hoy
    }

    fun enDemora(): Boolean =  this.estadoEnvio == EstadoEnvio.DEMORADO

    fun diasDemora(): Int{
        val fecha = this.fechaEstimada ?: return 0
        return if (LocalDate.now().isAfter(fecha)) {
            java.time.temporal.ChronoUnit.DAYS.between(fecha, LocalDate.now()).toInt()
        } else {
            0
        }
    }
}

enum class EstadoEnvio(val label: String) {
    EN_CAMINO("En Camino"),
    DEMORADO("Demorado"),
    ENTREGADO("Entregado")
}