package ar.edu.unsam.algo3.bootstrap

import ar.edu.unsam.algo3.Transportista
import ar.edu.unsam.algo3.repository.TransportistaRepository
import org.springframework.beans.factory.InitializingBean
import org.springframework.stereotype.Service

@Service
class TransportistaBootstrap(
    val transportistaRepository: TransportistaRepository,
) : InitializingBean {

    fun crearTransportistas(){
        val iniciales = listOf(
            Transportista(nombre = "Andreani", telefono = "0810-122-1112", cobertura = listOf("Nacional")),
            Transportista(nombre = "OCA", telefono = "0810-999-6222", cobertura = listOf("Nacional")),
            Transportista(nombre = "Correo Argentino", telefono = "0800-267-7267", cobertura = listOf("Nacional")),
            Transportista(nombre = "Urbano", telefono = "011-4000-1000", cobertura = listOf("AMBA", "Litoral")),
            Transportista(nombre = "Cruz del Sur", telefono = "0810-222-2789", cobertura = listOf("Patagonia"), activo = false),
        )
        iniciales.forEach{transportistaRepository.create(it)}
    }

    override fun afterPropertiesSet(){
        this.crearTransportistas()
    }
}