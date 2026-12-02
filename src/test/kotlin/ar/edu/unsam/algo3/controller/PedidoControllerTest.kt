package ar.edu.unsam.algo3.controller

import ar.edu.unsam.algo3.domain.Pedido
import ar.edu.unsam.algo3.dto.PedidoPendienteDTO
import ar.edu.unsam.algo3.dto.toPageDTO
import ar.edu.unsam.algo3.service.PedidoService
import io.mockk.every
import io.mockk.mockk
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class PedidoControllerTest {

    private val service = mockk<PedidoService>()
    private val controller = PedidoController(service)

    @Test
    fun getPedidosSuccess() {
        val dtosSimulados = listOf(
            PedidoPendienteDTO(nroSeguimiento = "AR-1", cliente = "A", destino = "B", producto = "C")
        ).toPageDTO(page = 0, size = 10)

        every { service.getPedidosPendientes("Mena", 0, 10) } returns dtosSimulados

        val response = controller.pedidos(buscar = "Mena", page = 0, size = 10)

        assertEquals(1, response.content.size)
        assertEquals("AR-1", response.content.first().nroSeguimiento)
        assertEquals(1, response.totalElements)
    }

    @Test
    fun crearPedidoSuccess() {
        val pedido = Pedido().apply { cliente = "Mena" }
        every { service.crear(pedido) } returns pedido

        val response = controller.crear(pedido)

        assertEquals("Mena", response.cliente)
    }
}