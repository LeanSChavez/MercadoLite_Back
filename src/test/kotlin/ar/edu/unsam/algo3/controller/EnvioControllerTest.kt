package ar.edu.unsam.algo3

import ar.edu.unsam.algo3.dto.EnvioPageObject
import ar.edu.unsam.algo3.dto.toPageDTO
import ar.edu.unsam.algo3.service.EnvioService
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import java.time.LocalDate

class EnvioControllerTest {

    private val service = mockk<EnvioService>()
    private val controller = EnvioController(service)

    @Test
    fun listaEnviosSuccess() {
        val enviosSimulados = listOf(
            EnvioPageObject(
                id = 1,
                seguimiento = "AR-100",
                cliente = "Mena",
                localidad = "San Martin",
                estado = EstadoEnvio.EN_CAMINO,
                nombreTransportista = "Andreani",
                fechaEstimada = LocalDate.of(2026, 12, 1)
            )
        ).toPageDTO(page = 0, size = 10)

        every { service.getEnviosPage("Mena", 0, 10) } returns enviosSimulados

        val response = controller.listaEnvios(busqueda = "Mena", page = 0, size = 10)

        assertEquals(1, response.content.size)
        assertEquals("AR-100", response.content.first().seguimiento)
        assertEquals(1, response.totalElements)
        verify(exactly = 1) { service.getEnviosPage("Mena", 0, 10) }
    }

    @Test
    fun entregarSuccess() {
        val envioEntregado = EnvioPageObject(
            id = 1,
            seguimiento = "AR-100",
            cliente = "Mena",
            localidad = "San Martin",
            estado = EstadoEnvio.ENTREGADO,
            nombreTransportista = "Andreani",
            fechaEstimada = LocalDate.of(2026, 12, 1)
        )

        every { service.entregar(1) } returns envioEntregado

        val response = controller.actualizar(1)

        assertEquals(1, response.id)
        assertEquals(EstadoEnvio.ENTREGADO, response.estado)
        verify(exactly = 1) { service.entregar(1) }
    }
}