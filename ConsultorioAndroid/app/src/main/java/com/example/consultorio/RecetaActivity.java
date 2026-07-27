package com.example.consultorio;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class RecetaActivity extends AppCompatActivity {

    private TextView tvMedicoReceta, tvPacienteReceta, tvMotivoReceta, tvDiagnosticoReceta, tvHoraReceta, tvMedicamentosReceta;
    private Button btnCerrarReceta;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_receta);

        tvMedicoReceta = findViewById(R.id.tvMedicoReceta);
        tvPacienteReceta = findViewById(R.id.tvPacienteReceta);
        tvMotivoReceta = findViewById(R.id.tvMotivoReceta);
        tvDiagnosticoReceta = findViewById(R.id.tvDiagnosticoReceta);
        tvHoraReceta = findViewById(R.id.tvHoraReceta);
        tvMedicamentosReceta = findViewById(R.id.tvMedicamentosReceta);
        btnCerrarReceta = findViewById(R.id.btnCerrarReceta);

        String medico = getIntent().getStringExtra("DOCTOR");
        String paciente = getIntent().getStringExtra("PACIENTE");
        String motivo = getIntent().getStringExtra("MOTIVO");
        String diagnostico = getIntent().getStringExtra("DIAGNOSTICO");
        String hora = getIntent().getStringExtra("HORA_SALIDA");
        ArrayList<String> medicamentos = getIntent().getStringArrayListExtra("MEDICAMENTOS");

        if (tvMedicoReceta != null) tvMedicoReceta.setText("Médico: " + medico);
        if (tvPacienteReceta != null) tvPacienteReceta.setText("Paciente: " + paciente);
        if (tvMotivoReceta != null) tvMotivoReceta.setText("Motivo: " + motivo);
        if (tvDiagnosticoReceta != null) tvDiagnosticoReceta.setText("Diagnóstico / Indicaciones:\n" + diagnostico);
        if (tvHoraReceta != null) tvHoraReceta.setText("Hora de salida: " + hora);

        if (medicamentos != null && tvMedicamentosReceta != null) {
            StringBuilder sb = new StringBuilder();
            for (String med : medicamentos) {
                sb.append("• ").append(med).append("\n");
            }
            tvMedicamentosReceta.setText(sb.toString().trim());
        }

        if (btnCerrarReceta != null) {
            btnCerrarReceta.setOnClickListener(v -> finish());
        }
    }
}


