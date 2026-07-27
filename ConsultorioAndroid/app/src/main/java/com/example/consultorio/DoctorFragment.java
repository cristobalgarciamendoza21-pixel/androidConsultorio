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

public class DoctorFragment extends Fragment {

    private EditText etDocNombre, etDocApellidoPaterno, etDocApellidoMaterno, etDocEspecialidad, etDocHorario, etDocTelefono;
    private Button btnGuardarDoctor;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_registrar_doctor, container, false);

        etDocNombre = view.findViewById(R.id.etDocNombre);
        etDocApellidoPaterno = view.findViewById(R.id.etDocApellidoPaterno);
        etDocApellidoMaterno = view.findViewById(R.id.etDocApellidoMaterno);
        etDocEspecialidad = view.findViewById(R.id.etDocEspecialidad);
        etDocHorario = view.findViewById(R.id.etDocHorario);
        etDocTelefono = view.findViewById(R.id.etDocTelefono);
        btnGuardarDoctor = view.findViewById(R.id.btnGuardarDoctor);

        btnGuardarDoctor.setOnClickListener(v -> validarYGuardarDoctor());

        return view;
    }

    private boolean validarSoloLetras(String texto) {
        String regex = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$";
        return Pattern.matches(regex, texto);
    }

    private boolean validarEstructuraHorario(String horario) {
        // Valida formato estricto HH:MM-HH:MM (horas 00-23, minutos 00-59)
        String regex = "^([01]\\d|2[0-3]):([0-5]\\d)-([01]\\d|2[0-3]):([0-5]\\d)$";
        return Pattern.matches(regex, horario);
    }

    private void validarYGuardarDoctor() {
        String nombre = etDocNombre.getText().toString().trim();
        String apellidoPaterno = etDocApellidoPaterno.getText().toString().trim();
        String apellidoMaterno = etDocApellidoMaterno.getText().toString().trim();
        String especialidad = etDocEspecialidad.getText().toString().trim();
        String horario = etDocHorario.getText().toString().trim();
        String telefono = etDocTelefono.getText().toString().trim();

        if (nombre.isEmpty() || apellidoPaterno.isEmpty() || apellidoMaterno.isEmpty() || especialidad.isEmpty() || horario.isEmpty() || telefono.isEmpty()) {
            Toast.makeText(getContext(), "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!validarSoloLetras(nombre)) {
            etDocNombre.setError("El nombre solo debe contener letras");
            etDocNombre.requestFocus();
            return;
        }

        if (!validarSoloLetras(apellidoPaterno)) {
            etDocApellidoPaterno.setError("El apellido paterno solo debe contener letras");
            etDocApellidoPaterno.requestFocus();
            return;
        }

        if (!validarSoloLetras(apellidoMaterno)) {
            etDocApellidoMaterno.setError("El apellido materno solo debe contener letras");
            etDocApellidoMaterno.requestFocus();
            return;
        }

        if (!validarSoloLetras(especialidad)) {
            etDocEspecialidad.setError("La especialidad solo debe contener letras");
            etDocEspecialidad.requestFocus();
            return;
        }

        if (!validarEstructuraHorario(horario)) {
            etDocHorario.setError("Formato inválido (Horas 00-23, Minutos 00-59 sin espacios extra)");
            etDocHorario.requestFocus();
            Toast.makeText(getContext(), "Ejemplo válido: 09:00-14:00", Toast.LENGTH_LONG).show();
            return;
        }

        try {
            AdminSQLiteOpenHelper admin = new AdminSQLiteOpenHelper(requireContext());
            SQLiteDatabase db = admin.getWritableDatabase();

            ContentValues registro = new ContentValues();
            registro.put("nombre", nombre);
            registro.put("apellido_paterno", apellidoPaterno);
            registro.put("apellido_materno", apellidoMaterno);
            registro.put("especialidad", especialidad);
            registro.put("horario", horario);
            registro.put("telefono", telefono);

            long resultado = db.insert("doctores", null, registro);
            db.close();

            if (resultado != -1) {
                Toast.makeText(getContext(), "Doctor registrado con éxito", Toast.LENGTH_SHORT).show();
                etDocNombre.setText("");
                etDocApellidoPaterno.setText("");
                etDocApellidoMaterno.setText("");
                etDocEspecialidad.setText("");
                etDocHorario.setText("");
                etDocTelefono.setText("");
            } else {
                Toast.makeText(getContext(), "Error al registrar el doctor en la base de datos", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            Toast.makeText(getContext(), "Excepción: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}

