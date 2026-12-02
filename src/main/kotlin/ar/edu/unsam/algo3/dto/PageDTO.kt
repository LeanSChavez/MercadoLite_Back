package ar.edu.unsam.algo3.dto

import kotlin.math.ceil

data class PageDTO<T>(
    val content: List<T>,
    val page: Int,
    val size: Int,
    val totalElements: Int,
    val totalPages: Int
)

fun <T> List<T>.toPageDTO(page: Int, size: Int): PageDTO<T> {
    val totalElements = this.size
    val totalPages = if (totalElements == 0) 1 else ceil(totalElements.toDouble() / size).toInt()

    val elementosPaginados = this
        .drop(page * size)
        .take(size)

    return PageDTO(
        content = elementosPaginados,
        page = page,
        size = size,
        totalElements = totalElements,
        totalPages = totalPages
    )
}