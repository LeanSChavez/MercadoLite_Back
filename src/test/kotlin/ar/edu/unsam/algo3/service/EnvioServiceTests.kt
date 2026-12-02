package ar.edu.unsam.algo3.service

import ar.edu.unsam.algo3.Envio
import ar.edu.unsam.algo3.Transportista
import ar.edu.unsam.algo3.domain.EstadoPedido
import ar.edu.unsam.algo3.domain.Pedido
import ar.edu.unsam.algo3.dto.CrearEnvioDTO
import ar.edu.unsam.algo3.repository.EnvioRepository
import ar.edu.unsam.algo3.repository.PedidoRepository
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import java.time.LocalDate

class EnvioServiceTest {

    private val envioRepository = mockk<EnvioRepository>()
    private val transportistaService = mockk<TransportistaService>()
    private val pedidoRepository = mockk<PedidoRepository>()

    private val pedidoService = PedidoService(pedidoRepository)
    private val service = EnvioService(envioRepository, transportistaService, pedidoService)

    private fun crearEnvioDePrueba(id: Int = 1, seguimiento: String = "AR-100", cliente: String = "Mena"): Envio {
        val pedido = Pedido().apply {
            this.nroSeguimiento = seguimiento
            this.cliente = cliente
            this.producto = "Teclado"
            this.direccion = "Mitre 123"
            this.localidad = "San Martin"
        }
        return Envio(
                pedido = pedido,
                transportista = Transportista(nombre = "Andreani"),
                fechaEstimada = LocalDate.of(2026, 12, 4),
        ).apply {
            this.id = id
        }
    }

    @Test
    fun getEnviosPageFiltraYPaginaCorrectamente() {
        val envios = listOf(
                crearEnvioDePrueba(id = 1, seguimiento = "AR-100", cliente = "Mena"),
                crearEnvioDePrueba(id = 2, seguimiento = "AR-200", cliente = "Enzo")
        )
        every { envioRepository.buscar("Mena", null) } returns listOf(envios.first())

        val page = service.getEnviosPage(busqueda = "Mena", page = 0, size = 10)

        assertEquals(1, page.content.size)
        assertEquals("AR-100", page.content.first().seguimiento)
        assertEquals(1, page.totalElements)
    }

    @Test
    fun envioPorIdDevuelveElEnvioCuandoExiste() {
        val envio = crearEnvioDePrueba(id = 5)
        every { envioRepository.findById(5) } returns envio

        val resultado = service.envioPorId(5)

        assertEquals(5, resultado.id)
        assertEquals("AR-100", resultado.seguimiento)
    }

    @Test
    fun envioPorIdLanzaNotFoundExceptionCuandoNoExiste() {
        every { envioRepository.findById(99) } returns null

        assertThrows<NotFoundException> {
            service.envioPorId(99)
        }
    }

    @Test
    fun entregarMarcaElEnvioComoEntregadoYActualizaElRepositorio() {
        val envio = crearEnvioDePrueba(id = 1)
        every { envioRepository.findById(1) } returns envio
        every { envioRepository.update(envio) } returns envio

        val dto = service.entregar(1)

        assertEquals(1, dto.id)
        verify(exactly = 1) { envioRepository.update(envio) }
    }

    @Test
    fun crearConPedidoExistenteLoConfirmaYCreaElEnvio() {
        val pedidoExistente = Pedido().apply {
            nroSeguimiento = "AR-100"
            cliente = "Mena"
            estado = EstadoPedido.PENDIENTE
        }
        val dto = CrearEnvioDTO(
                seguimiento = "AR-100",
                cliente = "Mena",
                direccion = "Mitre 123",
                localidad = "San Martin",
                producto = "Monitor",
                nombreTransportista = "Andreani",
                fechaEstimada = LocalDate.of(2026, 12, 4),
        )
        val envioCreado = crearEnvioDePrueba(id = 10, seguimiento = "AR-100", cliente = "Mena")

        every { envioRepository.existeSeguimiento("AR-100", null) } returns false
        every { pedidoRepository.findBySeguimiento("AR-100") } returns pedidoExistente
                every { pedidoRepository.update(pedidoExistente) } returns pedidoExistente
        every { transportistaService.transportistaPorNombre("Andreani") } returns Transportista(nombre = "Andreani")
        every { envioRepository.create(any()) } returns envioCreado
        every { envioRepository.findById(10) } returns envioCreado

        val resultado = service.crear(dto)

        assertEquals(EstadoPedido.CONFIRMADO, pedidoExistente.estado)
        assertEquals(10, resultado.id)
        assertEquals("Mena", resultado.cliente)
        verify(exactly = 1) { pedidoRepository.update(pedidoExistente) }
        verify(exactly = 1) { envioRepository.create(any()) }
    }

    @Test
    fun actualizarModificaLosDatosDelEnvioYDelPedido() {
        val envioExistente = crearEnvioDePrueba(id = 3, seguimiento = "AR-100", cliente = "Viejo")
        val dto = CrearEnvioDTO(
                seguimiento = "AR-100",
                cliente = "Viejo",
                direccion = "Belgrano 456",
                localidad = "Villa Ballester",
                producto = "Mouse",
                nombreTransportista = "OCA",
                fechaEstimada = LocalDate.of(2026, 12, 4),
        )

        
        every { envioRepository.findById(3) } returns envioExistente
        every { transportistaService.transportistaPorNombre("OCA") } returns Transportista(nombre = "OCA")
        every { envioRepository.update(envioExistente) } returns envioExistente

        val resultado = service.actualizar(3, dto)

        assertEquals("AR-100", resultado.seguimiento)
        assertEquals("Viejo", resultado.cliente)
        assertEquals("OCA", resultado.nombreTransportista)
        verify(exactly = 1) { envioRepository.update(envioExistente) }
    }

    @Test
    fun noPermiteEditarUnEnvioEntregado() {
        val envio = crearEnvioDePrueba()
        envio.entregar()
        val dto = CrearEnvioDTO("AR-100", "Mena", "Mitre 123", "San Martin", "Teclado", "Andreani", LocalDate.of(2026, 12, 4))
        every { envioRepository.findById(1) } returns envio
        every { transportistaService.transportistaPorNombre("Andreani") } returns Transportista(nombre = "Andreani")
        assertThrows<BusinessException> { service.actualizar(1, dto) }
        verify(exactly = 0) { envioRepository.update(any()) }
    }

    @Test
    fun noCreaEnvioSiElPedidoNoExiste() {
        val dto = CrearEnvioDTO("AR-999", "Mena", "Mitre 123", "San Martin", "Teclado", "Andreani", LocalDate.of(2026, 12, 4))
        every { pedidoRepository.findBySeguimiento("AR-999") } returns null
        assertThrows<NotFoundException> { service.crear(dto) }
        verify(exactly = 0) { envioRepository.create(any()) }
    }

    @Test
    fun siFallaLaConfirmacionSeEliminaElEnvioYElPedidoSiguePendiente() {
        val pedido = Pedido().apply { nroSeguimiento = "AR-100"; cliente = "Mena" }
        val dto = CrearEnvioDTO("AR-100", "Mena", "Mitre 123", "San Martin", "Teclado", "Andreani", LocalDate.of(2026, 12, 4))
        val envio = crearEnvioDePrueba(id = 10)
        every { pedidoRepository.findBySeguimiento("AR-100") } returns pedido
        every { transportistaService.transportistaPorNombre("Andreani") } returns Transportista(nombre = "Andreani")
        every { envioRepository.existeSeguimiento("AR-100", null) } returns false
        every { envioRepository.create(any()) } returns envio
        every { pedidoRepository.update(pedido) } throws RuntimeException("error al confirmar")
        every { envioRepository.delete(10) } returns true
        assertThrows<RuntimeException> { service.crear(dto) }
        assertEquals(EstadoPedido.PENDIENTE, pedido.estado)
        verify(exactly = 1) { envioRepository.delete(10) }
    }
}