package com.example.consultorio;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {

    private Button btnWifi, btnMaps, btnRegistro, btnListaPacientes, btnExplorador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        btnWifi = findViewById(R.id.btnWifi);
        btnMaps = findViewById(R.id.btnMaps);
        btnRegistro = findViewById(R.id.btnRegistro);
        btnListaPacientes = findViewById(R.id.btnListaPacientes);
        btnExplorador = findViewById(R.id.btnExplorador);

        // 1. Detalles de WiFi
        btnWifi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuActivity.this, WifiActivity.class);
                startActivity(intent);
            }
        });

        // 2. Ubicación
        btnMaps.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuActivity.this, MapsActivity.class);
                startActivity(intent);
            }
        });

        // 3. Registrar Paciente y Consulta
        btnRegistro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuActivity.this, RegistroActivity.class);
                startActivity(intent);
            }
        });

        // 4. Visualizar Pacientes y Doctores
        btnListaPacientes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuActivity.this, ListaPacientesActivity.class);
                startActivity(intent);
            }
        });

        // 5. Explorador de Tablas (SQLite)
        btnExplorador.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuActivity.this, ExploradorTablasActivity.class);
                startActivity(intent);
            }
        });
    }
}


