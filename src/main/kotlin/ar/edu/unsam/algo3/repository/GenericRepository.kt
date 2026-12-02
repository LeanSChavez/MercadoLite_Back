package ar.edu.unsam.algo3.repository

import ar.edu.unsam.algo3.Envio

interface Entidad {
    var id: Int;
}

abstract class GenericRepository<T: Entidad> {
    protected val elementos = mutableListOf<T>()
    protected val lock = Any()
    private var ultimoId = 1

    open fun create(elemento: T): T = synchronized(lock){
        elemento.id = ultimoId++
        elementos.add(elemento)
        elemento
    }

    fun contador(estado: (T) -> Boolean): Int = synchronized(lock){

        return getAll().count(estado)
    }



    open fun getAll(): List<T> = synchronized(lock){
        elementos.toList()
    }

    open fun findById(id: Int): T? = synchronized(lock){
        elementos.find { it.id == id }
    }

    open fun update(elemento: T): T = synchronized(lock){
        val index = elementos.indexOfFirst { it.id == elemento.id }
        if (index < 0){
            throw NoSuchElementException("No se encontró elemento con id <${elemento.id}>")
        }
        elementos[index] = elemento
        elemento
    }

    open fun delete(id: Int) = synchronized(lock){
        val elemento = findById(id)
            ?: throw NoSuchElementException("No se encontró el elemento con id <${id}>")
        elementos.remove(elemento)
    }
}
