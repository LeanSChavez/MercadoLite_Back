package ar.edu.unsam.algo3.dto
import ar.edu.unsam.algo3.Envio
import ar.edu.unsam.algo3.EstadoEnvio
import java.time.LocalDate


data class KPIDashboard(
    val pendienteEnvios: Int,
    val enCamino: Int,
    val entregadosHoy: Int,
    val demorados: Int
)

data class ListasDashboard(
    val id: Int,
    val seguimiento: String,
    val cliente: String,
    val localidad: String,
    val diasDemora: Int?,
    val fechaEstimada: LocalDate?

)

fun Envio.toListasDTO() = ListasDashboard(
    id = this.id,
    seguimiento = this.seguimiento,
    cliente = this.cliente,
    localidad = this.localidad,
    fechaEstimada = this.fechaEstimada,
    diasDemora = this.diasDemora(),)



