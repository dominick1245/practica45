package com.uteq.software.appsupabaseis2026_2.data

import com.uteq.software.appsupabaseis2026_2.models.Noticia
import com.uteq.software.appsupabaseis2026_2.models.Revista
import com.uteq.software.appsupabaseis2026_2.models.VideoYoutube
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.postgrest.query.Order

/** Consultas a Supabase para las tres pantallas de la app. */
object UteqRepository {
    private const val LIMITE = 10L
    private val db get() = SupabaseManager.client

    /** Últimas 10 noticias, de la más reciente a la más antigua. */
    suspend fun ultimasNoticias(): List<Noticia> =
        db.from("noticias").select(
            Columns.raw(
                "id,titulo,categoria,fecha_publicacion,url,imagen," +
                    "color:datos_api->objCategoriaNotc->>gtColorIdentf"
            )
        ) {
            order("fecha_publicacion", Order.DESCENDING)
            limit(LIMITE)
        }.decodeList()

    /** Últimos 10 videos de resúmenes semanales, del más reciente al más antiguo. */
    suspend fun ultimosVideos(): List<VideoYoutube> =
        db.from("videos_youtube").select(
            Columns.list("id", "titulo", "fecha_publicacion", "url", "imagen")
        ) {
            order("fecha_publicacion", Order.DESCENDING)
            limit(LIMITE)
        }.decodeList()

    /**
     * Últimas 10 ediciones de la revista, ordenadas por año y mes descendente.
     * Se piden las 24 filas de los años más recientes (máximo 12 por año) y el
     * desempate por mes se hace aquí, así el orden no depende de cómo el SDK
     * combine varias llamadas a order().
     */
    suspend fun ultimasRevistas(): List<Revista> =
        db.from("revistas").select(
            Columns.list("id", "titulo", "anio", "mes", "url", "imagen")
        ) {
            order("anio", Order.DESCENDING)
            limit(24)
        }.decodeList<Revista>()
            .sortedWith(compareByDescending<Revista> { it.anio ?: 0 }.thenByDescending { it.mes ?: 0 })
            .take(LIMITE.toInt())
}
