package com.example.consultorio;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class ConsultaFragment extends Fragment {

    private Spinner spinnerPacientes, spinnerDoctores;
    private EditText etMotivo, etDiagnostico;
    private ListView lvSeleccionarMedicamentos;
    private Button btnGuardarConsulta;

    private ArrayList<String> listaNombresPacientes;
    private ArrayList<String> listaNombresDoctores;
    private ArrayList<String> listaNombresMedicamentos;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_consulta, container, false);

        spinnerPacientes = view.findViewById(R.id.spinnerPacientes);
        spinnerDoctores = view.findViewById(R.id.spinnerDoctores);
        etMotivo = view.findViewById(R.id.etMotivo);
        etDiagnostico = view.findViewById(R.id.etDiagnostico);
        lvSeleccionarMedicamentos = view.findViewById(R.id.lvSeleccionarMedicamentos);
        btnGuardarConsulta = view.findViewById(R.id.btnGuardarConsulta);

        lvSeleccionarMedicamentos.setChoiceMode(ListView.CHOICE_MODE_MULTIPLE);

        btnGuardarConsulta.setOnClickListener(v -> guardarConsultaYGenerarReceta());

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        cargarDatosSpinnersYMedicamentos();
    }

    private void cargarDatosSpinnersYMedicamentos() {
        listaNombresPacientes = new ArrayList<>();
        listaNombresDoctores = new ArrayList<>();
        listaNombresMedicamentos = new ArrayList<>();

        try {
            AdminSQLiteOpenHelper admin = new AdminSQLiteOpenHelper(requireContext());
            SQLiteDatabase db = admin.getReadableDatabase();

            Cursor cursorPacientes = db.rawQuery("SELECT nombre || ' ' || apellido_paterno || ' ' || apellido_materno FROM pacientes", null);
            if (cursorPacientes.moveToFirst()) {
                do {
                    listaNombresPacientes.add(cursorPacientes.getString(0));
                } while (cursorPacientes.moveToNext());
            }
            cursorPacientes.close();

            Cursor cursorDoctores = db.rawQuery("SELECT nombre || ' ' || apellido_paterno || ' ' || apellido_materno FROM doctores", null);
            if (cursorDoctores.moveToFirst()) {
                do {
                    listaNombresDoctores.add(cursorDoctores.getString(0));
                } while (cursorDoctores.moveToNext());
            }
            cursorDoctores.close();

            Cursor cursorMedicamentos = db.rawQuery("SELECT nombre FROM medicamentos", null);
            if (cursorMedicamentos.moveToFirst()) {
                do {
                    listaNombresMedicamentos.add(cursorMedicamentos.getString(0));
                } while (cursorMedicamentos.moveToNext());
            }
            cursorMedicamentos.close();

            db.close();
        } catch (Exception e) {
            Toast.makeText(getContext(), "Error al cargar datos: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }

        ArrayAdapter<String> adapterPacientes = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, listaNombresPacientes);
        adapterPacientes.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPacientes.setAdapter(adapterPacientes);

        ArrayAdapter<String> adapterDoctores = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, listaNombresDoctores);
        adapterDoctores.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDoctores.setAdapter(adapterDoctores);

        ArrayAdapter<String> adapterMedicamentos = new ArrayAdapter<>(requireContext(), android.R.layout.simple_list_item_multiple_choice, listaNombresMedicamentos);
        lvSeleccionarMedicamentos.setAdapter(adapterMedicamentos);
    }

    private void guardarConsultaYGenerarReceta() {
        if (spinnerPacientes.getSelectedItem() == null || spinnerDoctores.getSelectedItem() == null) {
            Toast.makeText(getContext(), "Faltan pacientes o doctores por registrar", Toast.LENGTH_SHORT).show();
            return;
        }

        String motivoTexto = etMotivo.getText().toString().trim();
        String diagnosticoTexto = etDiagnostico.getText().toString().trim();

        if (motivoTexto.isEmpty()) {
            etMotivo.setError("El motivo es obligatorio");
            etMotivo.requestFocus();
            Toast.makeText(getContext(), "Debe llenar el motivo de la consulta", Toast.LENGTH_SHORT).show();
            return;
        }

        if (diagnosticoTexto.isEmpty()) {
            etDiagnostico.setError("El diagnóstico es obligatorio");
            etDiagnostico.requestFocus();
            Toast.makeText(getContext(), "Debe llenar el diagnóstico", Toast.LENGTH_SHORT).show();
            return;
        }

        ArrayList<String> medicamentosSeleccionados = new ArrayList<>();
        SparseBooleanArray checkedPositions = lvSeleccionarMedicamentos.getCheckedItemPositions();
        for (int i = 0; i < checkedPositions.size(); i++) {
            int position = checkedPositions.keyAt(i);
            if (checkedPositions.valueAt(i)) {
                medicamentosSeleccionados.add(listaNombresMedicamentos.get(position));
            }
        }

        if (medicamentosSeleccionados.isEmpty()) {
            Toast.makeText(getContext(), "Debe seleccionar al menos un medicamento", Toast.LENGTH_SHORT).show();
            return;
        }

        String pacienteSeleccionado = spinnerPacientes.getSelectedItem().toString();
        String doctorSeleccionado = spinnerDoctores.getSelectedItem().toString();
        String horaSalidaActual = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());

        try {
            AdminSQLiteOpenHelper admin = new AdminSQLiteOpenHelper(requireContext());
            SQLiteDatabase db = admin.getWritableDatabase();

            ContentValues registro = new ContentValues();
            registro.put("paciente", pacienteSeleccionado);
            registro.put("doctor", doctorSeleccionado);
            registro.put("motivo", motivoTexto);
            registro.put("diagnostico", diagnosticoTexto);
            registro.put("hora_salida", horaSalidaActual);

            long resultado = db.insert("consultas", null, registro);
            db.close();

            if (resultado != -1) {
                Toast.makeText(getContext(), "Consulta guardada con éxito", Toast.LENGTH_SHORT).show();
                etMotivo.setText("");
                etDiagnostico.setText("");
                for (int i = 0; i < lvSeleccionarMedicamentos.getCount(); i++) {
                    lvSeleccionarMedicamentos.setItemChecked(i, false);
                }
            } else {
                Toast.makeText(getContext(), "Error al guardar en la base de datos", Toast.LENGTH_SHORT).show();
                return;
            }
        } catch (Exception e) {
            Toast.makeText(getContext(), "Excepción: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            return;
        }

        Intent intent = new Intent(getActivity(), RecetaActivity.class);
        intent.putExtra("PACIENTE", pacienteSeleccionado);
        intent.putExtra("DOCTOR", doctorSeleccionado);
        intent.putExtra("MOTIVO", motivoTexto);
        intent.putExtra("DIAGNOSTICO", diagnosticoTexto);
        intent.putExtra("HORA_SALIDA", horaSalidaActual);
        intent.putStringArrayListExtra("MEDICAMENTOS", medicamentosSeleccionados);
        startActivity(intent);
    }
}







