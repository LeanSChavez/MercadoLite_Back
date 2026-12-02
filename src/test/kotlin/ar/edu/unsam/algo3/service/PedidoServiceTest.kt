package ar.edu.unsam.algo3.service

import ar.edu.unsam.algo3.domain.Pedido
import ar.edu.unsam.algo3.repository.PedidoRepository
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.jupiter.api.Assertions.*
import kotlin.test.Test

class PedidoServiceTest {

    private val pedidoRepository = mockk<PedidoRepository>()
    private val pedidoService = PedidoService(pedidoRepository)

    @Test
    fun getPedidosPendientesCriterioVacioSuccess() {
        val pedido1 = Pedido().apply { cliente = "Enzo"; nroSeguimiento = "AR-100" }
        val pedido2 = Pedido().apply { cliente = "Manuel"; nroSeguimiento = "AR-101" }
        every { pedidoRepository.buscarPendientes("") } returns listOf(pedido1, pedido2)

        val result = pedidoService.getPedidosPendientes(criterio = "", page = 0, size = 10)

        assertEquals(2, result.content.size)
        assertEquals(2, result.totalElements)
        assertEquals(1, result.totalPages)
    }

    @Test
    fun getPedidosPendientesCriterioIndicadoSuccess() {
        val pedido3 = Pedido().apply { cliente = "Juan"; nroSeguimiento = "AR-102" }
        val pedido4 = Pedido().apply { cliente = "Pedro"; nroSeguimiento = "AR-103" }
        every { pedidoRepository.buscarPendientes("Pedro") } returns listOf( pedido4)

        val result = pedidoService.getPedidosPendientes(criterio = "Pedro", page = 0, size = 10)

        assertEquals(1, result.content.size)
        assertEquals("Pedro", result.content.first().cliente)
    }

    @Test
    fun crearPedidoOk() {
        val pedido5 = Pedido().apply { cliente = "Nuevo" }
        every { pedidoRepository.create(pedido5) } returns pedido5

        pedidoService.crear(pedido5)

        verify(exactly = 1) { pedidoRepository.create(pedido5) }
    }
}