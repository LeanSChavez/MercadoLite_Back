package ar.edu.unsam.algo3.service

import ar.edu.unsam.algo3.Envio
import ar.edu.unsam.algo3.dto.KPIDashboard
import kotlin.test.assertTrue
import io.mockk.every
import io.mockk.mockk
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import io.mockk.verify
import kotlin.collections.emptyList
import ar.edu.unsam.algo3.domain.Pedido
import ar.edu.unsam.algo3.dto.ListasDashboard
import java.time.LocalDate
import java.time.LocalDateTime

class DashboardServiceTest {

    private val serviceEnvio = mockk<EnvioService>()
    private val servicePedido = mockk<PedidoService>()

    private val serviceDash = DashboardService(serviceEnvio,servicePedido)


    @Test
    fun kpis(){
        every { serviceEnvio.cantEntregadosHoy() } returns 1
        every { serviceEnvio.cantEnCamino() } returns 2
        every { serviceEnvio.cantDemorados() } returns 1
        every { servicePedido.cantPendientes() } returns 10


    val kpis = serviceDash.obtenerKpis()

        val kpisEsperados = KPIDashboard(
            entregadosHoy = 1,
            enCamino = 2,
            demorados = 1,
            pendienteEnvios = 10
        )
        assertEquals(kpis,kpisEsperados)
        verify(exactly = 1) { serviceEnvio.cantEntregadosHoy() }
        verify(exactly = 1) { serviceEnvio.cantEnCamino() }
        verify(exactly = 1) { serviceEnvio.cantDemorados() }
        verify(exactly = 1) { servicePedido.cantPendientes() }
    }



    @Test
    fun demorados(){
        val pedido = Pedido().apply {
            cliente = "Lau"
            localidad = "Cordoba"

        }
        val envioDemorado = Envio(
            id = 3,
            pedido = pedido,
            fechaEstimada = LocalDate.now().minusDays(2)

        )

        every { serviceEnvio.demorados() } returns listOf(envioDemorado)

        val resultado = serviceDash.obtenerDemorados()

        assertEquals(1, resultado.size)
        verify(exactly = 1) { serviceEnvio.demorados() }
        assertEquals(2, resultado.first().diasDemora)



    }

    @Test
    fun proximos(){
        val pedido = Pedido().apply {
            cliente = "Mena"
            localidad = "BSAS"

        }
        val envioProximo = Envio(
            id = 2,
            pedido = pedido,
            fechaEstimada = LocalDate.now().plusDays(3)
        )

        every { serviceEnvio.proximos() } returns listOf(envioProximo)

        val resultado = serviceDash.obtenerProximos()

        assertEquals(1, resultado.size)
        assertEquals("Mena", resultado.first().cliente)
        verify(exactly = 1) { serviceEnvio.proximos() }
    }


    @Test
    fun vacias(){
        every { serviceEnvio.demorados() } returns emptyList()
        every { serviceEnvio.proximos() } returns emptyList()
        assertTrue(serviceDash.obtenerDemorados().isEmpty())
        assertTrue(serviceDash.obtenerProximos().isEmpty())

    }
}