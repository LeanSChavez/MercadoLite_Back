package ar.edu.unsam.algo3.service

import ar.edu.unsam.algo3.Transportista
import ar.edu.unsam.algo3.dto.TransportistaCreateDTO
import ar.edu.unsam.algo3.dto.TransportistasPaginadosDTO
import ar.edu.unsam.algo3.dto.TransportistaDTO
import ar.edu.unsam.algo3.repository.EnvioRepository
import ar.edu.unsam.algo3.dto.toDTO
import ar.edu.unsam.algo3.repository.TransportistaRepository
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.bind.annotation.ResponseStatus

@ResponseStatus(HttpStatus.BAD_REQUEST)
class BusinessException(msg: String) : RuntimeException(msg)

@Service    
class TransportistaService(private val transportistaRepository: TransportistaRepository, private val envioRepository: EnvioRepository) {

    fun getTransportistasPaginados(page: Int, limit:Int): TransportistasPaginadosDTO {
        val todos = transportistaRepository.getAll()

        if (limit == 0){
            return TransportistasPaginadosDTO(
                page= page,
                hasMore= false,
                total= todos.size,
                data= todos.map{ it.toDTO() },
            )
        }
        val desde= (page-1) * limit
        val hasta= minOf(desde + limit, todos.size)

        val pagina= if(desde >= todos.size) listOf() else todos.subList(desde, hasta)

        return TransportistasPaginadosDTO(
            page= page,
            hasMore= hasta < todos.size,
            total= todos.size,
            data= pagina.map { it.toDTO() },
        )

    }


    fun transportistaPorId(id: Int): Transportista =
        transportistaRepository.findById(id)
            ?: throw NotFoundException("No se encontro el transportista <$id>")

    fun transportistaPorNombre(nombre: String): Transportista = 
        transportistaRepository.findByNombre(nombre) ?: throw BusinessException("No existe un transportista llamado $nombre")


    fun getTransportistaDTO(id: Int): TransportistaDTO = transportistaPorId(id).toDTO()


    fun crear(datos: TransportistaCreateDTO) : TransportistaDTO{
        val transportista= Transportista(
            nombre = datos.nombre,
            telefono = datos.telefono,
            cobertura = datos.cobertura,
            activo = datos.activo,
        )
        return transportistaRepository.create(transportista).toDTO()
    }

    fun actualizar (id: Int, datos: TransportistaCreateDTO): TransportistaDTO{
        val transportista = transportistaPorId(id)
        transportista.nombre = datos.nombre
        transportista.telefono = datos.telefono
        transportista.cobertura = datos.cobertura
        transportista.activo = datos.activo
        return transportistaRepository.update(transportista).toDTO()
    }

    fun borrar(id: Int){
        val transportista= transportistaPorId(id)
        val tieneEnvios= envioRepository.getAll().any { it.transportista?.id == id }

        if (tieneEnvios){
            throw BusinessException("No se puede borrar ${transportista.nombre}: tiene envios asignados")
        }

        transportistaRepository.delete(id)
    }

    fun obtenerActivos(): List<TransportistaDTO> =
        transportistaRepository.obtenerActivos()
            .map { it.toDTO() }

}   
