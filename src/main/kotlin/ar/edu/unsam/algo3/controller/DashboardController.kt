package ar.edu.unsam.algo3.controller

import ar.edu.unsam.algo3.dto.KPIDashboard
import ar.edu.unsam.algo3.dto.ListasDashboard
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController
import ar.edu.unsam.algo3.service.DashboardService



@RestController
@CrossOrigin(origins = ["*"])
class DashboardController (private val dashboardService: DashboardService){

    @GetMapping("/dashboard/kpis")
    fun getKpis(): KPIDashboard {
        return dashboardService.obtenerKpis()
    }
    @GetMapping("/dashboard/demorados")
    fun getDemoras(): List<ListasDashboard> {
        return dashboardService.obtenerDemorados()
    }

    @GetMapping("/dashboard/proximos")
    fun getProximos(): List<ListasDashboard> {
        return dashboardService.obtenerProximos()
    }
}