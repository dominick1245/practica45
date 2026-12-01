package com.uteq.software.appsupabaseis2026_2.utils

import android.view.View
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding

/**
 * Con edge-to-edge la cabecera verde se dibuja detrás de la barra de estado:
 * se le suma el alto de esa barra arriba, y la raíz se separa de la barra de
 * navegación abajo.
 */
fun ajustarBarrasDelSistema(raiz: View, cabecera: View) {
    val arribaOriginal = cabecera.paddingTop
    ViewCompat.setOnApplyWindowInsetsListener(raiz) { v, insets ->
        val b = insets.getInsets(WindowInsetsCompat.Type.systemBars())
        v.updatePadding(left = b.left, right = b.right, bottom = b.bottom)
        cabecera.updatePadding(top = arribaOriginal + b.top)
        insets
    }
}
