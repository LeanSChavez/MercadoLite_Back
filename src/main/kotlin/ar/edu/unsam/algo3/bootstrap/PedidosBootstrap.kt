package ar.edu.unsam.algo3.bootstrap

import org.springframework.beans.factory.InitializingBean
import ar.edu.unsam.algo3.repository.PedidoRepository
import org.springframework.stereotype.Service

@Service
class PedidosBootstrap(
    val pedidosRepository: PedidoRepository
) : InitializingBean {

    fun crearPedidos(){
        pedidosRepository.apply {
            create("Enzo", "Red Nail Polish", "San nicolas 2490", "Villa del park", 5)
            create("Leandro", "Apple", "Calle falsa 123", "Villa celina", 16)
            create("Mena","Juice","Spain 5417","San Martin", 29)
        }
    }

    override fun afterPropertiesSet() {
        this.crearPedidos()
    }

}