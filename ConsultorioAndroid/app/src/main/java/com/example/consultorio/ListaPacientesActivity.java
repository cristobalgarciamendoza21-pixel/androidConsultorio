package com.example.consultorio;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class ListaPacientesActivity extends AppCompatActivity {

    private ListView lvPacientes;
    private ArrayList<String> listaInformacion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_pacientes);

        lvPacientes = findViewById(R.id.lvPacientes);
        cargarConsultasYPacientes();
    }

    private void cargarConsultasYPacientes() {
        AdminSQLiteOpenHelper admin = new AdminSQLiteOpenHelper(this);
        SQLiteDatabase db = admin.getReadableDatabase();

        listaInformacion = new ArrayList<>();

        String query = "SELECT paciente, doctor, motivo, diagnostico, hora_salida FROM consultas";
        Cursor cursor = db.rawQuery(query, null);

        if (cursor.moveToFirst()) {
            do {
                String paciente = cursor.getString(0);
                String doctor = cursor.getString(1);
                String motivo = cursor.getString(2);
                String diagnostico = cursor.getString(3);
                String hora = cursor.getString(4);

                String info = "👤 Paciente: " + paciente + "\n" +
                        "🩺 Doctor: " + doctor + "\n" +
                        "📝 Motivo: " + motivo + "\n" +
                        "🔍 Diagnóstico: " + diagnostico + "\n" +
                        "⏰ Hora de salida: " + hora;

                listaInformacion.add(info);
            } while (cursor.moveToNext());
        } else {
            listaInformacion.add("No hay consultas registradas todavía.");
        }

        cursor.close();
        db.close();

        ArrayAdapter<String> adaptador = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listaInformacion);
        lvPacientes.setAdapter(adaptador);
    }
}
