package ar.edu.unsam.algo3

import ar.edu.unsam.algo3.dto.EnvioPageObject
import ar.edu.unsam.algo3.service.EnvioService
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController
import ar.edu.unsam.algo3.dto.CrearEnvioDTO
import ar.edu.unsam.algo3.EstadoEnvio



import ar.edu.unsam.algo3.dto.EnvioDetalleDTO
import ar.edu.unsam.algo3.dto.PageDTO
import org.springframework.web.bind.annotation.*


@RestController
@CrossOrigin(origins = ["*"])
class EnvioController(private val envioService: EnvioService) {

    @GetMapping("/envioPage")
    fun listaEnvios(
        @RequestParam(defaultValue = "") busqueda: String,
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "10") size: Int,
        @RequestParam(required = false) estado: EstadoEnvio? = null,
    ): PageDTO<EnvioPageObject> {
        return envioService.getEnviosPage(busqueda, page, size, estado)
    }

    @PatchMapping("/envioPage/{id}/entregar")
    fun actualizar(@PathVariable id : Int): EnvioPageObject =
        envioService.entregar(id)

    @GetMapping("/envios/{id}")
    fun detalle(@PathVariable id: Int): EnvioDetalleDTO =
        envioService.detalle(id)

    @PostMapping("/envios")
    fun crear(@RequestBody dto: CrearEnvioDTO): EnvioDetalleDTO =
        envioService.crear(dto)

    @PutMapping("/envios/{id}")
    fun actualizar(@PathVariable id: Int, @RequestBody dto: CrearEnvioDTO,): EnvioDetalleDTO =
        envioService.actualizar(id, dto)



}