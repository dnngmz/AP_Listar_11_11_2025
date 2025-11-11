package com.example.ap_listar_11_11_2025;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    EditText edtNombreRol, edtDescripcionRol;
    Button btnGuardarRol;
    ListView lvRoles;
    DBHelper db; // tu helper SQLite
    ArrayAdapter<Rol> adapter;
    ArrayList<Rol> listaRoles;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Referencias

        edtNombreRol = findViewById(R.id.edtNombreRol);
        edtDescripcionRol = findViewById(R.id.edtDescripcionRol);
        btnGuardarRol = findViewById(R.id.btnGuardarRol);
        lvRoles = findViewById(R.id.lvRoles);

        db = new DBHelper(this);

        cargarRoles();

        btnGuardarRol.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String descripcion = edtDescripcionRol.getText().toString();
                String nombre = edtNombreRol.getText().toString();
                if (nombre.isEmpty()) {
                    Toast.makeText(MainActivity.this, "El nombre es obligatorio", Toast.LENGTH_SHORT).show();
                }

                Rol rol = new Rol(nombre, descripcion);

                // Insertar en DB
                boolean exito = db.insertarRol2(rol);

                if (exito) {
                    Toast.makeText(MainActivity.this, "Rol guardado", Toast.LENGTH_SHORT).show();
                    edtNombreRol.setText("");
                    edtDescripcionRol.setText("");
                    cargarRoles(); // refrescar lista
                } else {
                    Toast.makeText(MainActivity.this, "El nombre es obligatorio", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void cargarRoles() {
        listaRoles = db.obtenerRoles();
        adapter = new ArrayAdapter<> (this,
                android.R.layout.simple_list_item_1,
                listaRoles);
        lvRoles.setAdapter(adapter);
    }
}