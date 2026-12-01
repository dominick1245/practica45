package com.uteq.software.appsupabaseis2026_2.utils

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.core.net.toUri

object Enlaces {
    /**
     * Abre la URL con un Intent implícito: el sistema la entrega a la app que la
     * maneje (YouTube para los videos, el navegador para noticias y revistas).
     */
    fun abrir(context: Context, url: String?) {
        if (url.isNullOrBlank()) {
            Toast.makeText(context, "Este elemento no tiene enlace", Toast.LENGTH_SHORT).show()
            return
        }
        try {
            context.startActivity(Intent(Intent.ACTION_VIEW, url.trim().toUri()))
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(context, "No hay una app para abrir el enlace", Toast.LENGTH_SHORT).show()
        }
    }
}
