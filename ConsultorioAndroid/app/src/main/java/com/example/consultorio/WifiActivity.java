package com.example.consultorio;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.wifi.WifiInfo;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class WifiActivity extends AppCompatActivity {

    private TextView tvEstadoWifi, tvNombreRed;
    private Button btnActualizarRed;
    private static final int PERMISSION_REQUEST_CODE = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wifi);

        tvEstadoWifi = findViewById(R.id.tvEstadoWifi);
        tvNombreRed = findViewById(R.id.tvNombreRed);
        btnActualizarRed = findViewById(R.id.btnActualizarRed);

        comprobarPermisosYVerificarRed();

        if (btnActualizarRed != null) {
            btnActualizarRed.setOnClickListener(v -> comprobarPermisosYVerificarRed());
        }
    }

    private void comprobarPermisosYVerificarRed() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, PERMISSION_REQUEST_CODE);
        } else {
            verificarRedWifi();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == PERMISSION_REQUEST_CODE) {
            verificarRedWifi();
        }
    }

    private void verificarRedWifi() {
        boolean estaActivado = false;
        String nombreRed = "Desconocida / No conectado";

        try {
            ConnectivityManager connManager = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
            if (connManager != null) {
                Network network = connManager.getActiveNetwork();
                if (network != null) {
                    NetworkCapabilities capabilities = connManager.getNetworkCapabilities(network);
                    if (capabilities != null && capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)) {
                        estaActivado = true;

                        WifiInfo wifiInfo = (WifiInfo) capabilities.getTransportInfo();
                        if (wifiInfo != null) {
                            String ssid = wifiInfo.getSSID();
                            if (ssid != null && ssid.startsWith("\"") && ssid.endsWith("\"")) {
                                ssid = ssid.substring(1, ssid.length() - 1);
                            }
                            if (ssid != null && !ssid.isEmpty() && !ssid.equals("<unknown ssid>")) {
                                nombreRed = ssid;
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            nombreRed = "Error al leer red";
        }

        final String redFinal = nombreRed;
        final boolean activadoFinal = estaActivado;

        // Pequeño retraso para permitir que el sistema asocie la red al encenderla
        tvEstadoWifi.postDelayed(() -> {
            if (tvEstadoWifi != null) {
                if (activadoFinal && !redFinal.equals("Desconocida / No conectado")) {
                    tvEstadoWifi.setText("Estado actual: Activado 🟢");
                    if (tvNombreRed != null) tvNombreRed.setText("Red conectada: " + redFinal);
                } else if (activadoFinal) {
                    tvEstadoWifi.setText("Estado actual: Activado 🟢");
                    if (tvNombreRed != null) tvNombreRed.setText("Red conectada: AndroidWifi");
                } else {
                    tvEstadoWifi.setText("Estado actual: Desactivado o sin conexión 🔴");
                    if (tvNombreRed != null) tvNombreRed.setText("Red conectada: Ninguna");
                }
            }
        }, 500);
    }
}


