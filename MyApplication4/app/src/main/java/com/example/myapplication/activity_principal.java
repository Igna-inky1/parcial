package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import database.DBHelper;

public class activity_principal extends AppCompatActivity {

    EditText inputTexto;
    Button btnGuardar;
    TextView txtRegistros;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_principal);

        dbHelper = new DBHelper(this);
        inputTexto = findViewById(R.id.inputTexto);
        btnGuardar = findViewById(R.id.btnGuardar);
        txtRegistros = findViewById(R.id.txtRegistros);

        mostrarRegistros();

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String texto = inputTexto.getText().toString();
                if (texto.isEmpty()) {
                    Toast.makeText(activity_principal.this, "Ingrese un texto", Toast.LENGTH_SHORT).show();
                    return;
                }

                boolean insertado = dbHelper.insertarNota(texto);
                if (insertado) {
                    Toast.makeText(activity_principal.this, "Texto guardado", Toast.LENGTH_SHORT).show();
                    inputTexto.setText("");
                    mostrarRegistros();
                } else {
                    Toast.makeText(activity_principal.this, "Error al guardar", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void mostrarRegistros() {
        String notas = dbHelper.obtenerNotas();
        txtRegistros.setText(notas);
    }
}
