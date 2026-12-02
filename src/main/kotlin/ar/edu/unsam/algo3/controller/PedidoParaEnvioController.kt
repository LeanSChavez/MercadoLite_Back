package ar.edu.unsam.algo3.controller

import ar.edu.unsam.algo3.dto.PedidoParaEnvioDTO
import ar.edu.unsam.algo3.service.PedidoService
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RestController

@RestController
@CrossOrigin(origins = ["*"])
class PedidoParaEnvioController(private val pedidoService: PedidoService) {
    @GetMapping("/envios/pedido/{seguimiento}")
    fun pedidoParaEnvio(@PathVariable seguimiento: String): PedidoParaEnvioDTO =
        PedidoParaEnvioDTO(pedidoService.obtenerPedidoPendiente(seguimiento))
}