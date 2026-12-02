package ar.edu.unsam.algo3.controller

import ar.edu.unsam.algo3.dto.TransportistaCreateDTO
import ar.edu.unsam.algo3.dto.TransportistaDTO
import ar.edu.unsam.algo3.service.TransportistaService
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@CrossOrigin(origins = ["*"])
class TransportistaController (private val transportistaService: TransportistaService) {

    @GetMapping("/transportistas")
    fun getTransportistas(
        @RequestParam(defaultValue = "1") page: Int,
        @RequestParam(defaultValue = "2") limit: Int,
        ) = transportistaService.getTransportistasPaginados(page, limit)

    @GetMapping("/transportistas/activos")
    fun getTransportistasPendientes(): List<TransportistaDTO> =
        transportistaService.obtenerActivos()


    @GetMapping("/transportistas/{id}")
    fun getTransportista(@PathVariable id: Int): TransportistaDTO= transportistaService.getTransportistaDTO(id)

    @PostMapping("/transportistas")
    fun crear(@RequestBody datos: TransportistaCreateDTO): TransportistaDTO= transportistaService.crear(datos)

    @PutMapping("/transportistas/{id}")
    fun actualizar(@PathVariable id: Int, @RequestBody datos: TransportistaCreateDTO): TransportistaDTO= transportistaService.actualizar(id, datos)

    @DeleteMapping("/transportistas/{id}")
    fun borrar(@PathVariable id : Int)= transportistaService.borrar(id)
}