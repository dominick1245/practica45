package com.uteq.software.appsupabaseis2026_2.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/** Fila de la tabla public.noticias (sin la columna datos_api). */
@Serializable
data class Noticia(
    val id: Long? = null,
    val titulo: String? = null,
    val categoria: String? = null,
    @SerialName("fecha_publicacion") val fechaPublicacion: String? = null,
    val url: String? = null,
    val imagen: String? = null,
    /** Color de la categoría, extraído de datos_api->objCategoriaNotc->>gtColorIdentf. */
    val color: String? = null
)

/** Fila de la tabla public.videos_youtube. */
@Serializable
data class VideoYoutube(
    val id: Long? = null,
    val titulo: String? = null,
    @SerialName("fecha_publicacion") val fechaPublicacion: String? = null,
    val url: String? = null,
    val imagen: String? = null
)

/** Fila de la tabla public.revistas. */
@Serializable
data class Revista(
    val id: Long? = null,
    val titulo: String? = null,
    val anio: Int? = null,
    val mes: Int? = null,
    val url: String? = null,
    val imagen: String? = null
)
