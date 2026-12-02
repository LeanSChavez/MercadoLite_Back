package ar.edu.unsam.algo3.domain

import ar.edu.unsam.algo3.EstadoEnvio
import ar.edu.unsam.algo3.repository.Entidad
import java.sql.Date
import java.time.LocalDate

class Pedido(override var id: Int = 0) : Entidad {
    var nroSeguimiento = ""
    var cliente = ""
    var producto = ""
    var productoId: Int = 0
    var direccion = ""
    var localidad = ""
    var mail = ""
    var telefono = ""
    var metodo = ""
    var cantidad = 1
    var fecha = ""
    var estado : EstadoPedido = EstadoPedido.PENDIENTE

    fun cantPendientes(): Boolean{
        return this.estado == EstadoPedido.PENDIENTE
    }
}


enum class EstadoPedido {
    PENDIENTE,
    CONFIRMADO,
    CANCELADO
}