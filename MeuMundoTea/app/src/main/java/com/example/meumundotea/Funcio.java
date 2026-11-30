package com.example.meumundotea;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

public class Funcio extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // APLICA O TEMA SENSORIAL SE ATIVADO
        ThemeHelper.applyTheme(this);
        
        super.onCreate(savedInstanceState);

        // 🔥 FAZ O APP OCUPAR TELA TODA
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);

        setContentView(R.layout.funcio);

        // Configurar botão Home
        ImageView btnHome = findViewById(R.id.imageView10);
        if (btnHome != null) {
            btnHome.setOnClickListener(v -> {
                Intent intent = new Intent(Funcio.this, Menu.class);
                startActivity(intent);
                finish();
            });
        }

        // Configurar botão Voltar (imageView11)
        ImageView btnBack = findViewById(R.id.imageView11);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        // Configurar botões de funcionalidades
        findViewById(R.id.button6).setOnClickListener(v -> {
            startActivity(new Intent(Funcio.this, SentEmo.class));
        });

        findViewById(R.id.button7).setOnClickListener(v -> {
            startActivity(new Intent(Funcio.this, Sons.class));
        });
    }
}