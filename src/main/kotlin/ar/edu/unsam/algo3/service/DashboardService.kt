package ar.edu.unsam.algo3.service
import ar.edu.unsam.algo3.dto.ListasDashboard
import ar.edu.unsam.algo3.dto.KPIDashboard
import ar.edu.unsam.algo3.dto.toListasDTO
import org.springframework.stereotype.Service



@Service
class DashboardService(private val envioService: EnvioService, private val pedidoService: PedidoService) {

    fun obtenerKpis(): KPIDashboard {
        return KPIDashboard(
            pendienteEnvios = pedidoService.cantPendientes(),
            enCamino = envioService.cantEnCamino(),
            entregadosHoy = envioService.cantEntregadosHoy(),
            demorados = envioService.cantDemorados())
}

    fun obtenerDemorados(): List<ListasDashboard> {
        val total = envioService.demorados()
        return total.map { envio -> envio.toListasDTO() }
    }

    fun obtenerProximos(): List<ListasDashboard> {
        val total = envioService.proximos()
        return total.map { envio -> envio.toListasDTO() }
    }


}