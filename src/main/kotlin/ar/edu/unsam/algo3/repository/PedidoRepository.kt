package ar.edu.unsam.algo3.repository

import ar.edu.unsam.algo3.domain.EstadoPedido
import ar.edu.unsam.algo3.domain.Pedido
import org.springframework.stereotype.Component
import org.springframework.stereotype.Repository

@Component
class PedidoRepository : GenericRepository<Pedido>() {
    private var proximoId: Int = 100000

    fun create(
        clienteAAsignar: String,
        productoAAsignar: String,
        direccionAAsignar: String,
        localidadAAsignar: String,
        productoID: Int = 0,
    ) : Pedido {
        val pedido = Pedido().apply{
            cliente = clienteAAsignar
            producto = productoAAsignar
            direccion = direccionAAsignar
            localidad = localidadAAsignar
            this.productoId = productoID

        }
        return create(pedido)
    }

    override fun create(pedido: Pedido): Pedido = synchronized(lock) {
        if (pedido.nroSeguimiento.isBlank()){
            pedido.nroSeguimiento = "${proximoId++}"
        }
        super.create(pedido)
    }

    fun findBySeguimiento(nroSeguimiento : String): Pedido? = synchronized(lock){
        elementos.find{ it.nroSeguimiento == nroSeguimiento}
    }

    fun buscarPendientes(criterio: String): List<Pedido> = synchronized(lock){
        elementos.filter { pedido ->
            pedido.estado == EstadoPedido.PENDIENTE && (
                criterio.isBlank() ||
                    pedido.nroSeguimiento.contains(criterio, ignoreCase = true) ||
                    pedido.cliente.contains(criterio, ignoreCase = true))
        }
    }
}