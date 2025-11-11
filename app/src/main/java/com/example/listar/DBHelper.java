package com.example.listar;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.util.ArrayList;

public class DBHelper extends SQLiteOpenHelper {

    //constructor de la clase
    public DBHelper(@Nullable Context context)
    {
        //invocar al constructor de la clase padre
        super(context, "Helper.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        //tabla roles
        db.execSQL("CREATE TABLE roles(" +
                "id INTEGRER PRIMARY KEY AUTOINCREMENT, " +
                "nombre TEXT UNIQUE NOT NULL, " +
                "descripcion TEXT)"
        );

        //TABLA USUARIOS
        db.execSQL("CREATE TABLE usuarios(" +
                "id INTEGRER PRIMARY KEY AUTOINCREMENT, " +
                "nombre TEXT, " +
                "apellido TEXT, " +
                "correo TEXT UNIQUE, " +
                "contrasena TEXT, " +
                "telefono TEXT, " +
                "fecha_nac TEXT, " +
                "verificado INTEGRER DEFAULT 0, " +
                "id_rol INTEGRER, " +
                "FOREIGN KEY(id_rol) REFERENCES roles(id))"
        );


    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS usuarios");
        db.execSQL("DROP TABLE IF EXISTS roles");
        onCreate(db);
    }
    public boolean insertRol(Rol rol)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put("nombre", rol.getNombre());
        values.put("descripcion", rol.getDescripcion());

        long resultado = db.insert("roles", null, values);
        return resultado != -1;
    }
    //obtener roles

    public ArrayList<Rol> obtenerRoles(){
        ArrayList<Rol> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM roles", null);

        if(cursor.moveToFirst())
        {
            do{
                Rol rol = new Rol();
                rol.setNombre(cursor.getString(0));
                rol.setDescripcion(cursor.getString(1));
                lista.add(rol);
            }while (cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }
}
