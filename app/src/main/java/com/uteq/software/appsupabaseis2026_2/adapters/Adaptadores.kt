package com.uteq.software.appsupabaseis2026_2.adapters

import android.content.Context
import android.content.res.ColorStateList
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.bumptech.glide.Glide
import com.uteq.software.appsupabaseis2026_2.R
import com.uteq.software.appsupabaseis2026_2.models.Noticia
import com.uteq.software.appsupabaseis2026_2.models.Revista
import com.uteq.software.appsupabaseis2026_2.models.VideoYoutube
import com.uteq.software.appsupabaseis2026_2.utils.Enlaces

/** Carga una imagen desde Internet con Glide, con marcador mientras llega y si falla. */
private fun ImageView.cargarUrl(url: String?) {
    Glide.with(this)
        .load(url)
        .placeholder(R.drawable.bg_imagen_cargando)
        .error(R.drawable.bg_imagen_cargando)
        .into(this)
}

/** Todas las vistas indicadas abren la misma URL. */
private fun abrirAlTocar(url: String?, vararg vistas: View) {
    vistas.forEach { v -> v.setOnClickListener { Enlaces.abrir(v.context, url) } }
}

// ---------------------------------------------------------------- Noticias

class NoticiaAdapter(context: Context, datos: List<Noticia>) :
    ArrayAdapter<Noticia>(context, 0, datos) {

    private class Holder(v: View) {
        val categoria: TextView = v.findViewById(R.id.txtCategoria)
        val titulo: TextView = v.findViewById(R.id.txtTitulo)
        val imagen: ImageView = v.findViewById(R.id.imgPortada)
        val fecha: TextView = v.findViewById(R.id.txtFecha)
        val boton: View = v.findViewById(R.id.btnAbrir)
        val enlace: TextView = v.findViewById(R.id.txtEnlace)
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val vista = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_noticia, parent, false).also { it.tag = Holder(it) }
        val h = vista.tag as Holder
        val n = getItem(position)!!

        h.categoria.text = n.categoria.orEmpty()
        h.categoria.visibility = if (n.categoria.isNullOrBlank()) View.GONE else View.VISIBLE
        // La etiqueta usa el color oficial de la categoría (viene en datos_api).
        h.categoria.backgroundTintList = ColorStateList.valueOf(colorCategoria(n.color))
        h.titulo.text = n.titulo?.trim().orEmpty()
        h.imagen.cargarUrl(n.imagen)
        h.fecha.text = context.getString(R.string.publicada_el, n.fechaPublicacion.orEmpty())
        h.enlace.text = n.url.orEmpty()
        abrirAlTocar(n.url, h.boton, h.enlace)
        return vista
    }

    private fun colorCategoria(hex: String?): Int =
        runCatching { Color.parseColor(hex) }
            .getOrDefault(ContextCompat.getColor(context, R.color.uteq_verde))
}

// ---------------------------------------------------------------- Videos

class VideoAdapter(context: Context, datos: List<VideoYoutube>) :
    ArrayAdapter<VideoYoutube>(context, 0, datos) {

    private class Holder(v: View) {
        val marco: View = v.findViewById(R.id.marcoPortada)
        val imagen: ImageView = v.findViewById(R.id.imgPortada)
        val titulo: TextView = v.findViewById(R.id.txtTitulo)
        val fecha: TextView = v.findViewById(R.id.txtFecha)
        val boton: View = v.findViewById(R.id.btnAbrir)
        val enlace: TextView = v.findViewById(R.id.txtEnlace)
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val vista = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_video, parent, false).also { it.tag = Holder(it) }
        val h = vista.tag as Holder
        val v = getItem(position)!!

        h.titulo.text = v.titulo?.trim().orEmpty()
        h.imagen.cargarUrl(v.imagen)
        h.fecha.text = context.getString(R.string.publicado_el, v.fechaPublicacion.orEmpty())
        h.enlace.text = v.url.orEmpty()
        // La portada, el botón y el enlace abren el video en YouTube o el navegador.
        abrirAlTocar(v.url, h.marco, h.boton, h.enlace)
        return vista
    }
}

// ---------------------------------------------------------------- Revistas

class RevistaAdapter(context: Context, datos: List<Revista>) :
    ArrayAdapter<Revista>(context, 0, datos) {

    private val meses = context.resources.getStringArray(R.array.meses)

    private class Holder(v: View) {
        val imagen: ImageView = v.findViewById(R.id.imgPortada)
        val titulo: TextView = v.findViewById(R.id.txtTitulo)
        val mesNombre: TextView = v.findViewById(R.id.txtMesNombre)
        val fecha: TextView = v.findViewById(R.id.txtFecha)
        val boton: View = v.findViewById(R.id.btnAbrir)
        val enlace: TextView = v.findViewById(R.id.txtEnlace)
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val vista = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_revista, parent, false).also { it.tag = Holder(it) }
        val h = vista.tag as Holder
        val r = getItem(position)!!
        val anio = r.anio ?: 0
        val mes = r.mes ?: 0

        h.imagen.cargarUrl(r.imagen)
        h.titulo.text = r.titulo.orEmpty()
        h.mesNombre.text = "${meses.getOrElse(mes - 1) { "" }} $anio".trim()
        h.fecha.text = context.getString(R.string.anio_mes, anio, mes)
        h.enlace.text = r.url.orEmpty()
        abrirAlTocar(r.url, h.imagen, h.boton, h.enlace)
        return vista
    }
}
