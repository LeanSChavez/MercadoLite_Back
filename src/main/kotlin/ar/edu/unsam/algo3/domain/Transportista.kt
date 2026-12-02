package ar.edu.unsam.algo3

import ar.edu.unsam.algo3.repository.Entidad

class Transportista(
    override var id : Int = 0,
    var nombre: String = "",
    var telefono : String = "",
    var cobertura: List<String> = listOf(),
    var activo: Boolean = true,
) : Entidad {
    val textoCoberturas: String
        get() = cobertura.joinToString(", ")
}

