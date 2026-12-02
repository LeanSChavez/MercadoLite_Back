package ar.edu.unsam.algo3.dto

import ar.edu.unsam.algo3.domain.Pedido

data class PedidoParaEnvioDTO(
    val seguimiento: String,
    val cliente: String,
    val direccion: String,
    val localidad: String,
    val producto: String,
) {
    constructor(pedido: Pedido) : this(
        seguimiento = pedido.nroSeguimiento,
        cliente = pedido.cliente,
        direccion = pedido.direccion,
        localidad = pedido.localidad,
        producto = pedido.producto,
    )
}