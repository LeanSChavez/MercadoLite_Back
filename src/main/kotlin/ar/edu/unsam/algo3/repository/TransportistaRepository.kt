package ar.edu.unsam.algo3.repository

import ar.edu.unsam.algo3.Transportista
import ar.edu.unsam.algo3.service.NotFoundException
import org.springframework.stereotype.Repository
import java.util.concurrent.atomic.AtomicInteger


@Repository
class TransportistaRepository : GenericRepository<Transportista>() {

    companion object {
        private val ultimoId = AtomicInteger(ID_INICIAL_REPOSITORY)
    }

    fun findByNombre(nombre: String): Transportista?= synchronized(lock){
        elementos.find { it.nombre.equals(nombre.trim(), ignoreCase= true) }
    }

    fun obtenerActivos(): List<Transportista> = synchronized(lock) {
        elementos.filter { it.activo }
    }
}
