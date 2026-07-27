package com.example.consultorio;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class AdminSQLiteOpenHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "consultorio.db";
    private static final int DATABASE_VERSION = 10;

    public AdminSQLiteOpenHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL("CREATE TABLE pacientes (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nombre TEXT, " +
                "apellido_paterno TEXT, " +
                "apellido_materno TEXT, " +
                "peso REAL, " +
                "estatura REAL, " +
                "telefono TEXT)");

        db.execSQL("CREATE TABLE doctores (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nombre TEXT, " +
                "apellido_paterno TEXT, " +
                "apellido_materno TEXT, " +
                "especialidad TEXT, " +
                "horario TEXT, " +
                "telefono TEXT)");

        db.execSQL("CREATE TABLE usuarios (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "usuario TEXT, " +
                "password TEXT, " +
                "rol TEXT)");

        db.execSQL("CREATE TABLE consultas (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "paciente TEXT, " +
                "doctor TEXT, " +
                "motivo TEXT, " +
                "diagnostico TEXT, " +
                "hora_salida TEXT)");

        db.execSQL("CREATE TABLE medicamentos (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nombre TEXT)");

        // 4 Medicamentos predeterminados
        db.execSQL("INSERT INTO medicamentos (nombre) VALUES ('Paracetamol 500mg')");
        db.execSQL("INSERT INTO medicamentos (nombre) VALUES ('Ibuprofeno 400mg')");
        db.execSQL("INSERT INTO medicamentos (nombre) VALUES ('Amoxicilina 500mg')");
        db.execSQL("INSERT INTO medicamentos (nombre) VALUES ('Loratadina 10mg')");

        // 4 registros por defecto en PACIENTES
        db.execSQL("INSERT INTO pacientes (nombre, apellido_paterno, apellido_materno, peso, estatura, telefono) VALUES ('Juan', 'Pérez', 'Gómez', 75.5, 1.75, '9511234567')");
        db.execSQL("INSERT INTO pacientes (nombre, apellido_paterno, apellido_materno, peso, estatura, telefono) VALUES ('María', 'López', 'Cruz', 60.0, 1.62, '9512345678')");
        db.execSQL("INSERT INTO pacientes (nombre, apellido_paterno, apellido_materno, peso, estatura, telefono) VALUES ('Carlos', 'García', 'Ruiz', 82.0, 1.80, '9513456789')");
        db.execSQL("INSERT INTO pacientes (nombre, apellido_paterno, apellido_materno, peso, estatura, telefono) VALUES ('Ana', 'Martínez', 'Sosa', 55.4, 1.60, '9514567890')");

        // 4 registros por defecto en DOCTORES
        db.execSQL("INSERT INTO doctores (nombre, apellido_paterno, apellido_materno, especialidad, horario, telefono) VALUES ('Roberto', 'Sánchez', 'Pérez', 'Cardiología', '09:00 - 14:00', '9511111111')");
        db.execSQL("INSERT INTO doctores (nombre, apellido_paterno, apellido_materno, especialidad, horario, telefono) VALUES ('Laura', 'Mendoza', 'Gómez', 'Pediatría', '10:00 - 15:00', '9512222222')");
        db.execSQL("INSERT INTO doctores (nombre, apellido_paterno, apellido_materno, especialidad, horario, telefono) VALUES ('Javier', 'Morales', 'Ruiz', 'Medicina General', '08:00 - 16:00', '9513333333')");
        db.execSQL("INSERT INTO doctores (nombre, apellido_paterno, apellido_materno, especialidad, horario, telefono) VALUES ('Sofia', 'Ramirez', 'Cruz', 'Dermatología', '12:00 - 19:00', '9514444444')");

        // 4 registros por defecto en USUARIOS
        db.execSQL("INSERT INTO usuarios (usuario, password, rol) VALUES ('admin', '1234', 'Administrador')");
        db.execSQL("INSERT INTO usuarios (usuario, password, rol) VALUES ('recepcion', '1234', 'Recepcionista')");
        db.execSQL("INSERT INTO usuarios (usuario, password, rol) VALUES ('doctor1', '1234', 'Doctor')");
        db.execSQL("INSERT INTO usuarios (usuario, password, rol) VALUES ('invitado', '1234', 'Consulta')");

        // 4 registros por defecto en CONSULTAS
        db.execSQL("INSERT INTO consultas (paciente, doctor, motivo, diagnostico, hora_salida) VALUES ('Juan Pérez', 'Dr. Roberto Sánchez', 'Dolor en el pecho', 'Presión arterial alta', '13:00')");
        db.execSQL("INSERT INTO consultas (paciente, doctor, motivo, diagnostico, hora_salida) VALUES ('María López', 'Dra. Laura Mendoza', 'Fiebre y tos', 'Infección en vías respiratorias', '12:30')");
        db.execSQL("INSERT INTO consultas (paciente, doctor, motivo, diagnostico, hora_salida) VALUES ('Carlos García', 'Dr. Javier Morales', 'Dolor abdominal', 'Gastritis aguda', '14:15')");
        db.execSQL("INSERT INTO consultas (paciente, doctor, motivo, diagnostico, hora_salida) VALUES ('Ana Martínez', 'Dra. Sofia Ramirez', 'Erupción en la piel', 'Dermatitis alérgica', '11:45')");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS pacientes");
        db.execSQL("DROP TABLE IF EXISTS doctores");
        db.execSQL("DROP TABLE IF EXISTS usuarios");
        db.execSQL("DROP TABLE IF EXISTS consultas");
        db.execSQL("DROP TABLE IF EXISTS medicamentos");
        onCreate(db);
    }
}

