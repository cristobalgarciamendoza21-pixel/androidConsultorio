package com.example.consultorio;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import java.util.regex.Pattern;

public class Registrar extends Fragment {

    private EditText etNombre, etApellidoPaterno, etApellidoMaterno, etPeso, etEstatura, etTelefono;
    private Button btnGuardar;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_registrar, container, false);

        etNombre = view.findViewById(R.id.etNombre);
        etApellidoPaterno = view.findViewById(R.id.etApellidoPaterno);
        etApellidoMaterno = view.findViewById(R.id.etApellidoMaterno);
        etPeso = view.findViewById(R.id.etPeso);
        etEstatura = view.findViewById(R.id.etEstatura);
        etTelefono = view.findViewById(R.id.etTelefono);
        btnGuardar = view.findViewById(R.id.btnGuardar);

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                validarYGuardarPaciente();
            }
        });

        return view;
    }
    private boolean validarSoloLetras(String texto) {
        String regex = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$";
        return Pattern.matches(regex, texto);
    }

    private void validarYGuardarPaciente() {
        String nombre = etNombre.getText().toString().trim();
        String apPaterno = etApellidoPaterno.getText().toString().trim();
        String apMaterno = etApellidoMaterno.getText().toString().trim();
        String strPeso = etPeso.getText().toString().trim();
        String strEstatura = etEstatura.getText().toString().trim();
        String telefono = etTelefono != null ? etTelefono.getText().toString().trim() : "";

        if (nombre.isEmpty() || apPaterno.isEmpty() || apMaterno.isEmpty() || strPeso.isEmpty() || strEstatura.isEmpty() || telefono.isEmpty()) {
            Toast.makeText(getContext(), "Por favor, completa todos los campos.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!validarSoloLetras(nombre)) {
            etNombre.setError("El nombre solo debe contener letras");
            etNombre.requestFocus();
            return;
        }

        if (!validarSoloLetras(apPaterno)) {
            etApellidoPaterno.setError("El apellido paterno solo debe contener letras");
            etApellidoPaterno.requestFocus();
            return;
        }

        if (!validarSoloLetras(apMaterno)) {
            etApellidoMaterno.setError("El apellido materno solo debe contener letras");
            etApellidoMaterno.requestFocus();
            return;
        }

        if (!telefono.matches("\\d+") || telefono.length() != 10) {
            Toast.makeText(getContext(), "Error: El teléfono debe contener exactamente 10 dígitos numéricos.", Toast.LENGTH_LONG).show();
            return;
        }

        double peso, estatura;
        try {
            peso = Double.parseDouble(strPeso);
            estatura = Double.parseDouble(strEstatura);
        } catch (NumberFormatException e) {
            Toast.makeText(getContext(), "Error en el formato numérico de peso o estatura.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (peso <= 0 || peso > 300) {
            Toast.makeText(getContext(), "Error: El peso debe ser mayor a 0 y máximo de 300 kg.", Toast.LENGTH_LONG).show();
            return;
        }

        if (estatura <= 0 || estatura > 3.0) {
            Toast.makeText(getContext(), "Error: La estatura debe ser mayor a 0 y máximo de 3 metros.", Toast.LENGTH_LONG).show();
            return;
        }

        try {
            AdminSQLiteOpenHelper admin = new AdminSQLiteOpenHelper(getContext());
            SQLiteDatabase db = admin.getWritableDatabase();

            ContentValues registro = new ContentValues();
            registro.put("nombre", nombre);
            registro.put("apellido_paterno", apPaterno);
            registro.put("apellido_materno", apMaterno);
            registro.put("peso", peso);
            registro.put("estatura", estatura);
            registro.put("telefono", telefono);

            long resultado = db.insert("pacientes", null, registro);
            db.close();

            if (resultado != -1) {
                Toast.makeText(getContext(), "Paciente registrado con éxito.", Toast.LENGTH_SHORT).show();
                limpiarCampos();
            } else {
                Toast.makeText(getContext(), "Error al registrar en la base de datos.", Toast.LENGTH_SHORT).show();
            }

        } catch (Exception e) {
            Toast.makeText(getContext(), "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    private void limpiarCampos() {
        etNombre.setText("");
        etApellidoPaterno.setText("");
        etApellidoMaterno.setText("");
        etPeso.setText("");
        etEstatura.setText("");
        if (etTelefono != null) etTelefono.setText("");
        etNombre.requestFocus();
    }
}



