package com.gxnova.appgxnova;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast; // Añadido para avisos

import androidx.appcompat.app.AppCompatActivity;

public class Auth extends AppCompatActivity {

    Button btnLogin;
    Button btnRegister;
    TextView tabLogin, tabRegister;
    LinearLayout layoutLogin, layoutRegister;

    // --- NUEVAS VARIABLES PARA VERIFICACIÓN ---
    LinearLayout btnSubirCedula, btnSubirSelfie, btnSubirPerfil;
    TextView txtNombreCedula, txtNombreSelfie, txtNombrePerfil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auth);

        // Vincular elementos existentes
        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);
        tabLogin = findViewById(R.id.tabLogin);
        tabRegister = findViewById(R.id.tabRegister);
        layoutLogin = findViewById(R.id.layoutLogin);
        layoutRegister = findViewById(R.id.layoutRegister);

        // --- VINCULAR NUEVOS ELEMENTOS DE REGISTRO ---
        btnSubirCedula = findViewById(R.id.btn_subir_cedula);
        btnSubirSelfie = findViewById(R.id.btn_subir_selfie);
        btnSubirPerfil = findViewById(R.id.btn_subir_perfil);

        txtNombreCedula = findViewById(R.id.txt_nombre_cedula);
        txtNombreSelfie = findViewById(R.id.txt_nombre_selfie);
        txtNombrePerfil = findViewById(R.id.txt_nombre_perfil);

        // --- LÓGICA DE CLICS PARA SUBIR ARCHIVOS ---
        // Por ahora lanzan un Toast, aquí es donde luego pondrás la lógica de cámara/galería
        btnSubirCedula.setOnClickListener(v -> {
            Toast.makeText(this, "Abriendo Galería para Cédula...", Toast.LENGTH_SHORT).show();
        });

        btnSubirSelfie.setOnClickListener(v -> {
            Toast.makeText(this, "Abriendo Cámara para Selfie...", Toast.LENGTH_SHORT).show();
        });

        btnSubirPerfil.setOnClickListener(v -> {
            Toast.makeText(this, "Abriendo Galería para Foto de Perfil...", Toast.LENGTH_SHORT).show();
        });


        // --- TU LÓGICA ORIGINAL DE INICIO Y REGISTRO ---
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Auth.this, Inicio.class);
                startActivity(intent);
            }
        });

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Auth.this, Inicio.class);
                startActivity(intent);
            }
        });

        // Lógica para seleccionar la pestaña "Iniciar Sesión"
        tabLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                layoutLogin.setVisibility(View.VISIBLE);
                layoutRegister.setVisibility(View.GONE);

                tabLogin.setBackgroundResource(R.drawable.bg_tab_active);
                tabLogin.setTextColor(getColor(R.color.gx_black));

                tabRegister.setBackgroundResource(R.drawable.bg_tab_inactive);
                tabRegister.setTextColor(getColor(R.color.gx_black));
            }
        });


        // Lógica para seleccionar la pestaña "Registrarse"
        tabRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                layoutLogin.setVisibility(View.GONE);
                layoutRegister.setVisibility(View.VISIBLE);

                tabRegister.setBackgroundResource(R.drawable.bg_tab_active);
                tabRegister.setTextColor(getColor(R.color.gx_black));

                tabLogin.setBackgroundResource(R.drawable.bg_tab_inactive);
                tabLogin.setTextColor(getColor(R.color.gx_black));
            }
        });
    }
}