package ar.edu.unsam.algo3.repository

import ar.edu.unsam.algo3.Envio
import ar.edu.unsam.algo3.EstadoEnvio
import ar.edu.unsam.algo3.domain.EstadoPedido
import ar.edu.unsam.algo3.service.NotFoundException
import org.springframework.stereotype.Repository
import java.time.LocalDate
import java.util.concurrent.atomic.AtomicInteger

@Repository
class EnvioRepository : GenericRepository<Envio>() {

    companion object {
        private val ultimoId = AtomicInteger(ID_INICIAL_REPOSITORY)
    }

    fun existeSeguimiento(seguimiento: String, idExcluir: Int? = null): Boolean = synchronized(lock) {
        getAll().any {
            it.id != idExcluir && it.seguimiento.equals(seguimiento.trim(), ignoreCase = true)
        }
    }

    fun demorados(): List<Envio> = synchronized(lock) {
        return getAll().filter { it.enDemora() }.take(4)
    }

    fun proximos(): List<Envio> = synchronized(lock){
        return getAll().filter { it.enCamino() }.sortedBy { it.fechaEstimada }.take(4)
    }

    fun buscar(busqueda: String, estado: EstadoEnvio? = null): List<Envio> = synchronized(lock) {
        getAll().filter { envio ->
            val coincideTexto = busqueda.isBlank() ||
                    envio.seguimiento.contains(busqueda, ignoreCase = true) ||
                    envio.cliente.contains(busqueda, ignoreCase = true)

            val coincideEstado = estado == null || envio.estadoEnvio == estado

            coincideTexto && coincideEstado
        }
    }


}