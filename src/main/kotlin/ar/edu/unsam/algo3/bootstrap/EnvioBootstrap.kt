package ar.edu.unsam.algo3.bootstrap

import ar.edu.unsam.algo3.Envio
import ar.edu.unsam.algo3.domain.EstadoPedido
import ar.edu.unsam.algo3.service.TransportistaService
import ar.edu.unsam.algo3.repository.EnvioRepository
import ar.edu.unsam.algo3.repository.PedidoRepository
import org.springframework.beans.factory.InitializingBean
import org.springframework.stereotype.Service
import java.time.LocalDate


@Service
class EnvioBootstrap(
    val envioRepository: EnvioRepository,
    val pedidoRepository: PedidoRepository,
    val transportistaService: TransportistaService,
    val transportistaBootstrap: TransportistaBootstrap,
) : InitializingBean {

    override fun afterPropertiesSet() {
        crearEnvios()
    }

    fun crearEnvios() {
        val andreani = transportistaService.transportistaPorNombre("Andreani")

        val pedido1 = pedidoRepository.create(
            clienteAAsignar = "Diego Sosa",
            productoAAsignar = "Red Lipstick",
            direccionAAsignar = "Av. Colón 123",
            localidadAAsignar = "Córdoba, Córdoba",
            productoID = 4
        ).apply { estado = EstadoPedido.CONFIRMADO }

        val pedido2 = pedidoRepository.create(
            clienteAAsignar = "Nicolás Herrera",
            productoAAsignar = "Annibale Colombo Sofa",
            direccionAAsignar = "San Martín 456",
            localidadAAsignar = "S. M. de Tucumán, Tucumán",
            productoID = 12
        ).apply { estado = EstadoPedido.CONFIRMADO }


        val pedido3 = pedidoRepository.create(
            clienteAAsignar = "Mariana López",
            productoAAsignar = "Wooden Bathroom Sink With Mirror",
            direccionAAsignar = "Belgrano 321",
            localidadAAsignar = "Salta, Salta",
            productoID = 15
        ).apply { estado = EstadoPedido.CONFIRMADO }

        val pedido4 = pedidoRepository.create(
            clienteAAsignar = "Valentina Díaz",
            productoAAsignar = "Apple",
            direccionAAsignar = "Las Heras 654",
            localidadAAsignar = "Mendoza, Mendoza",
            productoID = 16
        ).apply { estado = EstadoPedido.CONFIRMADO }

        val pedido5 = pedidoRepository.create(
            clienteAAsignar = "Agustina Rojas",
            productoAAsignar = "Cucumber",
            direccionAAsignar = "Sarmiento 987",
            localidadAAsignar = "Bahía Blanca, Bs. As.",
            productoID = 21

        ).apply { estado = EstadoPedido.CONFIRMADO }

        val pedido6 = pedidoRepository.create(
            clienteAAsignar = "Camila Acosta",
            productoAAsignar = "House Showpiece Plant",
            direccionAAsignar = "Alvear 159",
            localidadAAsignar = "Salta, Salta",
            productoID = 45

        ).apply { estado = EstadoPedido.CONFIRMADO }

        val enviosIniciales = listOf(
            Envio(
                pedido = pedido1,
                transportista = andreani,
                fechaEstimada = LocalDate.of(2026, 7, 1)
            ),
            Envio(
                pedido = pedido2,
                transportista = andreani,
                fechaEstimada = LocalDate.of(2027, 9, 1)
            ),
            Envio(
                pedido = pedido3,
                transportista = andreani,
                fechaEstimada = LocalDate.of(2026, 6, 30)
            ),
            Envio(
                pedido = pedido4,
                transportista = andreani,
                fechaEstimada = LocalDate.of(2026, 7, 3)
            ),
            Envio(
                pedido = pedido5,
                transportista = andreani,
                fechaEstimada = LocalDate.of(2026, 7, 4)
            ),
            Envio(
                pedido = pedido6,
                transportista = andreani,
                fechaEstimada = LocalDate.of(2026, 12, 4)
            ),
        )

        enviosIniciales.forEach { envioRepository.create(it) }
    }
}