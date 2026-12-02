package ar.edu.unsam.algo3.controller
import ar.edu.unsam.algo3.domain.Pedido
import ar.edu.unsam.algo3.dto.PageDTO
import ar.edu.unsam.algo3.dto.PedidoPendienteDTO
import ar.edu.unsam.algo3.service.PedidoService
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMethod
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController


@RestController
@CrossOrigin(
    origins = ["*"],
    allowedHeaders = ["*"],
    methods = [
        RequestMethod.GET,
        RequestMethod.POST,
        RequestMethod.PATCH,
        RequestMethod.DELETE,
        RequestMethod.OPTIONS
    ]
)
class PedidoController(val pedidoService: PedidoService) {

    @GetMapping("/pedidos")
    fun pedidos(
        @RequestParam(required = false, defaultValue = "") buscar: String,
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "10") size: Int
    ): PageDTO<PedidoPendienteDTO> {
        return pedidoService.getPedidosPendientes(buscar, page, size)
    }

    @GetMapping("/pedidos/todos")
    fun todosLosPedidos(
        @RequestParam(required = false, defaultValue = "") buscar: String,
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "10") size: Int
    ): PageDTO<Pedido> {
        return pedidoService.obtenerTodosLosPedidos(buscar, page, size)
    }


    @PostMapping("/crearPedido")
        fun crear(@Valid @RequestBody pedidoBody: Pedido): Pedido{
            return pedidoService.crear(pedidoBody)
        }

    @PostMapping("/pedidos/{nroSeguimiento}/cancelar")
    fun cancelar(@PathVariable nroSeguimiento: String) {
        pedidoService.cancelar(nroSeguimiento)
    }
}