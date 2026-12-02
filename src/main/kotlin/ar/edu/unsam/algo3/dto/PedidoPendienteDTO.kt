package ar.edu.unsam.algo3.dto

import ar.edu.unsam.algo3.domain.EstadoPedido
import ar.edu.unsam.algo3.domain.Pedido

data class PedidoPendienteDTO (
    val nroSeguimiento : String,
    val cliente: String,
    val destino: String,
    val producto: String,
    val estado: EstadoPedido = EstadoPedido.PENDIENTE
) {
    constructor(pedido: Pedido) : this (
        nroSeguimiento = pedido.nroSeguimiento,
        cliente = pedido.cliente,
        destino = pedido.localidad,
        producto = pedido.producto,
        estado = pedido.estado
    )

}