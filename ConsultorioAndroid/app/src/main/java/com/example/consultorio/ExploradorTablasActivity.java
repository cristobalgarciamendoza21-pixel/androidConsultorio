package com.example.consultorio;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Spinner;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class ExploradorTablasActivity extends AppCompatActivity {

    private Spinner spinnerTablas;
    private ListView lvContenidoTabla;
    private ArrayList<String> listaContenido;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_explorador_tablas);

        spinnerTablas = findViewById(R.id.spinnerTablas);
        lvContenidoTabla = findViewById(R.id.lvContenidoTabla);

        final String[] tablas = {"usuarios", "doctores", "pacientes", "consultas", "medicamentos"};

        ArrayAdapter<String> adaptadorSpinner = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, tablas);
        spinnerTablas.setAdapter(adaptadorSpinner);

        cargarDatosDeTabla(tablas[0]);

        spinnerTablas.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String tablaSeleccionada = tablas[position];
                cargarDatosDeTabla(tablaSeleccionada);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }

    private void cargarDatosDeTabla(String nombreTabla) {
        listaContenido = new ArrayList<>();
        SQLiteDatabase db = null;
        Cursor cursor = null;

        try {
            AdminSQLiteOpenHelper admin = new AdminSQLiteOpenHelper(this);
            db = admin.getReadableDatabase();

            cursor = db.rawQuery("SELECT * FROM " + nombreTabla, null);

            if (cursor != null && cursor.moveToFirst()) {
                int totalColumnas = cursor.getColumnCount();
                do {
                    StringBuilder fila = new StringBuilder();
                    for (int i = 0; i < totalColumnas; i++) {
                        String nombreColumna = cursor.getColumnName(i);
                        String valorColumna = cursor.getString(i);
                        fila.append("[").append(nombreColumna).append("]: ").append(valorColumna != null ? valorColumna : "NULL").append("   ");
                    }
                    listaContenido.add(fila.toString().trim());
                } while (cursor.moveToNext());
            } else {
                listaContenido.add("La tabla '" + nombreTabla + "' está vacía o no tiene registros.");
            }

        } catch (Exception e) {
            listaContenido.add("Error al consultar la tabla: " + e.getMessage());
        } finally {
            if (cursor != null) cursor.close();
            if (db != null) db.close();
        }

        ArrayAdapter<String> adaptadorLista = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listaContenido);
        lvContenidoTabla.setAdapter(adaptadorLista);
    }
}


