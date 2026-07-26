package com.example.guia4

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class GrabadoraActivity : AppCompatActivity() {

    private lateinit var btnIniciarGrabacion: Button
    private lateinit var tvEstadoGrabacion: TextView

    private val solicitarPermiso = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { concedido ->
        if (concedido) {
            btnIniciarGrabacion.isEnabled = true
            tvEstadoGrabacion.text = getString(R.string.estado_esperando_permiso)
        } else {
            btnIniciarGrabacion.isEnabled = false
            tvEstadoGrabacion.text = getString(R.string.estado_permiso_denegado)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_grabadora)

        btnIniciarGrabacion = findViewById(R.id.btnIniciarGrabacion)
        tvEstadoGrabacion = findViewById(R.id.tvEstadoGrabacion)

        btnIniciarGrabacion.setOnClickListener {
            iniciarGrabacion()
        }

        // 1. Al iniciar, comprobar el estado del permiso RECORD_AUDIO
        comprobarPermisoInicial()
    }

    private fun comprobarPermisoInicial() {
        if (permisoConcedido()) {
            btnIniciarGrabacion.isEnabled = true
            tvEstadoGrabacion.text = getString(R.string.estado_esperando_permiso)
        } else {
            solicitarPermiso.launch(Manifest.permission.RECORD_AUDIO)
        }
    }

    // 2. Al presionar "Iniciar Grabación"
    private fun iniciarGrabacion() {
        if (permisoConcedido()) {
            tvEstadoGrabacion.text = getString(R.string.estado_grabando)
        } else {
            solicitarPermiso.launch(Manifest.permission.RECORD_AUDIO)
        }
    }

    private fun permisoConcedido(): Boolean {
        return ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.RECORD_AUDIO
        ) == PackageManager.PERMISSION_GRANTED
    }
}
