package com.uteq.software.appsupabaseis2026_2

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.graphics.Color
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.uteq.software.appsupabaseis2026_2.utils.ajustarBarrasDelSistema

/** Menú principal: abre cada una de las tres pantallas. */
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT))
        setContentView(R.layout.activity_main)
        ajustarBarrasDelSistema(findViewById(R.id.raiz), findViewById(R.id.cabecera))

        abrirAlTocar(R.id.cardNoticias, NoticiasActivity::class.java)
        abrirAlTocar(R.id.cardVideos, VideosActivity::class.java)
        abrirAlTocar(R.id.cardRevistas, RevistasActivity::class.java)
    }

    private fun abrirAlTocar(id: Int, destino: Class<*>) {
        findViewById<View>(id).setOnClickListener { startActivity(Intent(this, destino)) }
    }
}
