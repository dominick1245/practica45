package com.uteq.software.appsupabaseis2026_2

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.ListAdapter
import android.widget.ListView
import android.widget.ProgressBar
import android.widget.TextView
import android.graphics.Color
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.uteq.software.appsupabaseis2026_2.adapters.NoticiaAdapter
import com.uteq.software.appsupabaseis2026_2.adapters.RevistaAdapter
import com.uteq.software.appsupabaseis2026_2.adapters.VideoAdapter
import com.uteq.software.appsupabaseis2026_2.data.UteqRepository
import com.uteq.software.appsupabaseis2026_2.models.Noticia
import com.uteq.software.appsupabaseis2026_2.models.Revista
import com.uteq.software.appsupabaseis2026_2.models.VideoYoutube
import com.uteq.software.appsupabaseis2026_2.utils.SupabaseErrorHandler
import com.uteq.software.appsupabaseis2026_2.utils.ajustarBarrasDelSistema
import io.github.jan.supabase.exceptions.RestException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

/**
 * Pantalla base: cabecera verde + ListView + pie. Cada subclase indica qué
 * consulta hacer a Supabase y con qué adaptador mostrar los registros.
 */
abstract class ListaActivity<T> : AppCompatActivity() {

    protected abstract val titulo: String
    protected abstract val subtitulo: String
    @get:DrawableRes protected abstract val icono: Int
    protected abstract suspend fun cargar(): List<T>
    protected abstract fun crearAdapter(datos: List<T>): ListAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT))
        setContentView(R.layout.activity_lista)
        ajustarBarrasDelSistema(findViewById(R.id.raiz), findViewById(R.id.cabecera))

        findViewById<TextView>(R.id.txtTituloCabecera).text = titulo
        findViewById<TextView>(R.id.txtSubtituloCabecera).text = subtitulo
        findViewById<ImageView>(R.id.imgIconoCabecera).setImageResource(icono)
        findViewById<View>(R.id.btnVolver).setOnClickListener { finish() }

        val lista = findViewById<ListView>(R.id.lista)
        val progreso = findViewById<ProgressBar>(R.id.progreso)
        val vacio = findViewById<TextView>(R.id.txtVacio)
        lista.emptyView = vacio

        lifecycleScope.launch {
            progreso.visibility = View.VISIBLE
            vacio.text = ""
            try {
                lista.adapter = crearAdapter(cargar())
                vacio.setText(R.string.sin_registros)
            } catch (e: CancellationException) {
                throw e
            } catch (e: RestException) {
                vacio.setText(R.string.error_carga)
                SupabaseErrorHandler.show(this@ListaActivity, e)
            } catch (e: Exception) {
                vacio.setText(R.string.error_carga)
                SupabaseErrorHandler.show(this@ListaActivity, e)
            } finally {
                progreso.visibility = View.GONE
            }
        }
    }
}

class NoticiasActivity : ListaActivity<Noticia>() {
    override val titulo get() = getString(R.string.menu_noticias)
    override val subtitulo get() = getString(R.string.sub_noticias)
    override val icono = R.drawable.ic_periodico
    override suspend fun cargar() = UteqRepository.ultimasNoticias()
    override fun crearAdapter(datos: List<Noticia>) = NoticiaAdapter(this, datos)
}

class VideosActivity : ListaActivity<VideoYoutube>() {
    override val titulo get() = getString(R.string.menu_videos)
    override val subtitulo get() = getString(R.string.sub_videos)
    override val icono = R.drawable.ic_youtube
    override suspend fun cargar() = UteqRepository.ultimosVideos()
    override fun crearAdapter(datos: List<VideoYoutube>) = VideoAdapter(this, datos)
}

class RevistasActivity : ListaActivity<Revista>() {
    override val titulo get() = getString(R.string.menu_revistas)
    override val subtitulo get() = getString(R.string.sub_revistas)
    override val icono = R.drawable.ic_libro
    override suspend fun cargar() = UteqRepository.ultimasRevistas()
    override fun crearAdapter(datos: List<Revista>) = RevistaAdapter(this, datos)
}
