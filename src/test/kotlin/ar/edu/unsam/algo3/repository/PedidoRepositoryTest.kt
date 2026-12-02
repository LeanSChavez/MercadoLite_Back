package ar.edu.unsam.algo3.repository

import ar.edu.unsam.algo3.domain.Pedido
import io.kotest.core.spec.style.AnnotationSpec
import io.kotest.core.spec.style.Test
import org.junit.jupiter.api.Assertions.*

class PedidoRepositoryTest {

    private val repo = PedidoRepository()

    @Test
    fun creacionDePedidoSinIDSuccess(){
        val pedidoNuevo = Pedido().apply { cliente = "Manuel" }
        val pedidoCreado = repo.create(pedidoNuevo)

        assertEquals(1, repo.getAll().size)
    }

    @Test
    fun creacionDePedidosPasandoParametrosSuccess(){
        repo.create("Enzo", "mate", "los incas 1234", "CABA", 5)

        val pedidos = repo.getAll()
        assertEquals(1, pedidos.size)
        assertEquals("Enzo", pedidos.first().cliente)
    }

}