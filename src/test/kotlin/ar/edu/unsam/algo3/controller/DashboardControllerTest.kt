package ar.edu.unsam.algo3.controller
import ar.edu.unsam.algo3.service.DashboardService
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.assertEquals
import ar.edu.unsam.algo3.dto.ListasDashboard
import java.time.LocalDate
import ar.edu.unsam.algo3.dto.KPIDashboard

class DashboardControllerTest {
    private val service = mockk<DashboardService>()
    private val controller = DashboardController(service)


    @Test
    fun getProximos() {

        val listasProximos = listOf(
            ListasDashboard(
                id = 1,
                seguimiento = "ARS-109",
                cliente = "Mena",
                localidad = "BSAS",
                diasDemora = 0,
                fechaEstimada = LocalDate.of(2028, 12, 10)
            ),
            ListasDashboard(
                id = 2,
                seguimiento = "ARS-110",
                cliente = "Lau",
                localidad = "Cordoba",
                diasDemora = 0,
                fechaEstimada = LocalDate.of(2029, 1, 10)
                    )
        )

        every { service.obtenerProximos() } returns listasProximos

        val response = controller.getProximos()


        assertEquals(listasProximos, response)
        assertEquals(2, response.size)
        assertEquals("ARS-109", response.first().seguimiento)
        verify(exactly = 1) { service.obtenerProximos() }

    }


    @Test
    fun getKpis() {
        val kpisSimulados = KPIDashboard(
            entregadosHoy = 1,
            enCamino = 2,
            demorados = 1,
            pendienteEnvios = 10,
        )

        every { service.obtenerKpis() } returns kpisSimulados


        val response = controller.getKpis()

        assertEquals(kpisSimulados, response)
        verify(exactly = 1) { service.obtenerKpis() }
    }


    @Test
    fun getDemorados() {

        val listasDemorados = listOf(
            ListasDashboard(
                id = 1,
                seguimiento = "ARS-109",
                cliente = "Mica",
                localidad = "3 de Febrero",
                diasDemora = 2,
                fechaEstimada = LocalDate.of(2026, 11, 20)
            ),
            ListasDashboard(
                id = 2,
                seguimiento = "ARS-110",
                cliente = "Lau",
                localidad = "Cordoba",
                diasDemora = 11,
                fechaEstimada = LocalDate.of(2026, 11, 11)
            )
        )

        every { service.obtenerDemorados()} returns listasDemorados

        val response = controller.getDemoras()


        assertEquals(listasDemorados, response)
        assertEquals(2, response.size)
        assertEquals(2, response.first().diasDemora)
        verify(exactly = 1) { service.obtenerDemorados() }
}


}