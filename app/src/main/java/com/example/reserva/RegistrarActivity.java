package com.example.reserva;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegistrarActivity extends AppCompatActivity {

    EditText edtNome, edtEmaail, etdSenhaa;
    Button btnSalvar;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registrar);

        edtNome = findViewById(R.id.edtNome);
        edtEmaail = findViewById(R.id.edtEmaail);
        etdSenhaa = findViewById(R.id.edtSenha); //

        btnSalvar = findViewById(R.id.btnSalvar);

        btnSalvar.setOnClickListener(v -> {

            String nome = edtNome.getText().toString();
            String email = edtEmaail.getText().toString();
            String senha = etdSenhaa.getText().toString();

            if (nome.isEmpty() || email.isEmpty() || senha.isEmpty()) {
                Toast.makeText(this, "Preencha tudo", Toast.LENGTH_SHORT).show();
                return;
            }

            Toast.makeText(this, "Cadastro feito!", Toast.LENGTH_SHORT).show();

            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }
}