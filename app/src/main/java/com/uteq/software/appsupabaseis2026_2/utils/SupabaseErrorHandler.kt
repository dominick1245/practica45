package com.uteq.software.appsupabaseis2026_2.utils

import android.content.Context
import android.util.Log
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import io.github.jan.supabase.exceptions.RestException

object SupabaseErrorHandler {
    private const val TAG = "SupabaseErrorHandler"

    // Guía 9.2: errores que responde Supabase (tabla inexistente, permisos/RLS, etc.).
    // e.error = título corto del error; e.description = detalle.
    fun show(context: Context, e: RestException) {
        MaterialAlertDialogBuilder(context)
            .setTitle(e.error)
            .setMessage(e.description)
            .setPositiveButton("Aceptar", null)
            .show()
    }

    // Cualquier otro error (p. ej. sin internet), que no es RestException.

    fun show(context: Context, error: Throwable) {
        Log.e(TAG, "Error en Supabase", error)

        // Solo la primera línea: el mensaje completo de supabase-kt incluye
        // las cabeceras HTTP (y con ellas la API key).
        val detail = error.localizedMessage?.lineSequence()?.firstOrNull()?.takeIf { it.isNotBlank() }
            ?: "No se pudo completar la consulta."

        MaterialAlertDialogBuilder(context)
            .setTitle("Error de conexión")
            .setMessage(detail)
            .setPositiveButton("Aceptar", null)
            .show()
    }
}
