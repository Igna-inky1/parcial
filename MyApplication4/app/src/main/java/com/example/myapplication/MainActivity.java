package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import database.DBHelper;

public class MainActivity extends AppCompatActivity {

    EditText usernameInput, passwordInput;
    Button btnIngresar;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        usernameInput = findViewById(R.id.Username);
        passwordInput = findViewById(R.id.Password);
        btnIngresar = findViewById(R.id.Button);

        dbHelper = new DBHelper(this);
        dbHelper.insertDefaultUserIfNotExists();

        btnIngresar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = usernameInput.getText().toString();
                String password = passwordInput.getText().toString();

                if (dbHelper.checkUser(username, password)) {
                    Intent intent = new Intent(MainActivity.this, activity_principal.class);
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(MainActivity.this, "Credenciales incorrectas", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
