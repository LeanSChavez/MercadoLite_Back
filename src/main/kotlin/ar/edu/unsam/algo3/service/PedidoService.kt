package ar.edu.unsam.algo3.service
import ar.edu.unsam.algo3.domain.EstadoPedido
import ar.edu.unsam.algo3.domain.Pedido
import ar.edu.unsam.algo3.dto.PageDTO
import ar.edu.unsam.algo3.dto.PedidoPendienteDTO
import ar.edu.unsam.algo3.dto.toPageDTO
import ar.edu.unsam.algo3.repository.PedidoRepository
import org.springframework.stereotype.Service
import kotlin.math.ceil

@Service
class PedidoService(private val pedidoRepository: PedidoRepository){
    fun getPedidosPendientes(criterio: String, page: Int, size: Int): PageDTO<PedidoPendienteDTO> {
        return pedidoRepository.buscarPendientes(criterio)
            .map { PedidoPendienteDTO(it) }
            .toPageDTO(page, size)
    }

    fun crear(nuevoPedido: Pedido): Pedido{
        pedidoRepository.create(nuevoPedido)
        return nuevoPedido
    }

    fun cancelar(nroSeguimiento: String) {
        val pedido = pedidoRepository.findBySeguimiento(nroSeguimiento)
            ?: throw RuntimeException("Pedido no encontrado: $nroSeguimiento")
        if (pedido.estado != EstadoPedido.PENDIENTE) {
            throw IllegalStateException("No se puede cancelar un pedido en estado ${pedido.estado}")
        }

        pedido.estado = EstadoPedido.CANCELADO
    }

    fun obtenerTodosLosPedidos(buscar: String, page: Int, size: Int): PageDTO<Pedido> {
        return pedidoRepository.getAll()
            .toPageDTO(page, size)
    }
    fun cantPendientes(): Int{
        return pedidoRepository.getAll()
            .filter { it.estado == EstadoPedido.PENDIENTE }
            .count()
    }

    fun obtenerPedidoPendiente(seguimiento: String): Pedido {
        val pedido = pedidoRepository.findBySeguimiento(seguimiento.trim())
            ?: throw NotFoundException("No se pudo crear el envío porque el pedido ingresado no existe.")
        if (pedido.estado != EstadoPedido.PENDIENTE) {
            throw BusinessException("El pedido ya no está pendiente.")
        }
        return pedido
    }

    @Synchronized
    fun confirmarPedido(seguimiento: String): Pedido {
        val pedido = obtenerPedidoPendiente(seguimiento)
        pedido.estado = EstadoPedido.CONFIRMADO
        try {
            return pedidoRepository.update(pedido)
        } catch (error: Exception) {
            pedido.estado = EstadoPedido.PENDIENTE
            throw error
        }
    }
}