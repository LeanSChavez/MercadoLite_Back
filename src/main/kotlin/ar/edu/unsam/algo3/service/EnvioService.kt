package ar.edu.unsam.algo3.service

import ar.edu.unsam.algo3.Envio
import ar.edu.unsam.algo3.domain.EstadoPedido
import ar.edu.unsam.algo3.domain.Pedido
import ar.edu.unsam.algo3.dto.CrearEnvioDTO
import ar.edu.unsam.algo3.dto.EnvioDetalleDTO
import ar.edu.unsam.algo3.dto.EnvioPageObject
import ar.edu.unsam.algo3.dto.PageDTO
import ar.edu.unsam.algo3.dto.toDTO
import ar.edu.unsam.algo3.dto.toPageDTO
import ar.edu.unsam.algo3.repository.EnvioRepository
import ar.edu.unsam.algo3.repository.PedidoRepository
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.bind.annotation.ResponseStatus
import ar.edu.unsam.algo3.EstadoEnvio
import kotlin.math.ceil

@ResponseStatus(HttpStatus.NOT_FOUND)
class NotFoundException(msg: String) : RuntimeException(msg)

@Service
class EnvioService(
    private val envioRepository: EnvioRepository,
    private val transportistaService: TransportistaService,
    private val pedidoService: PedidoService
) {

    fun getEnviosPage(busqueda: String, page: Int, size: Int, estado: EstadoEnvio? = null): PageDTO<EnvioPageObject> {
        return envioRepository.buscar(busqueda, estado)
            .map { it.toDTO() }
            .toPageDTO(page, size)
    }

    fun envioPorId(id: Int): Envio =
        envioRepository.findById(id) ?: throw NotFoundException("No se encontro el envio <$id>")


    fun entregar(id: Int): EnvioPageObject {
        val envioNuevo = envioPorId(id)
        envioNuevo.entregar()
        envioRepository.update(envioNuevo)
        return envioNuevo.toDTO()
    }

    open fun cantEnCamino(): Int = envioRepository.contador { it.enCamino() }

    open fun cantEntregadosHoy(): Int = envioRepository.contador { it.entregadoHoy() }

    open fun cantDemorados(): Int = envioRepository.contador { it.enDemora() }

    fun demorados(): List<Envio> = envioRepository.demorados()

    fun proximos(): List<Envio> = envioRepository.proximos()

    fun detalle(id: Int): EnvioDetalleDTO {
        val envio = envioPorId(id)

        return EnvioDetalleDTO(
            id = envio.id,
            seguimiento = envio.seguimiento,
            cliente = envio.cliente,
            direccion = envio.direccion,
            localidad = envio.localidad,
            producto = envio.pedido?.producto.orEmpty(),
            nombreTransportista = envio.transportista?.nombre.orEmpty(),
            fechaEstimada = envio.fechaEstimada,
            estado = envio.estadoEnvio,
        )
    }

    @Synchronized
    fun crear(dto: CrearEnvioDTO): EnvioDetalleDTO {
        val pedido = pedidoService.obtenerPedidoPendiente(dto.seguimiento)
        val transportista = transportistaService.transportistaPorNombre(dto.nombreTransportista)
        val envio = Envio(pedido = pedido, transportista = transportista, fechaEstimada = dto.fechaEstimada)
        envio.validarDatos(dto)
        if (envioRepository.existeSeguimiento(dto.seguimiento))
            throw BusinessException("Ya existe un envío con ese número de seguimiento.")
        val creado = envioRepository.create(envio)
        try {
            pedidoService.confirmarPedido(dto.seguimiento)
        } catch (error: Exception) {
            envioRepository.delete(creado.id)
            throw error
        }
        return detalle(creado.id)
    }

    fun actualizar(id: Int, dto: CrearEnvioDTO): EnvioDetalleDTO {
        val envio = envioPorId(id)
        val transportista = transportistaService.transportistaPorNombre(dto.nombreTransportista)
        envio.actualizar(dto, transportista)
        envioRepository.update(envio)
        return detalle(id)
    }
}