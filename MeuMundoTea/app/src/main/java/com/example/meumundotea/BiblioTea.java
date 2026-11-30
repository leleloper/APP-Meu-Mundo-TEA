package com.example.meumundotea;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

public class BiblioTea extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // APLICA O TEMA ANTES DO SUPER.ONCREATE
        ThemeHelper.applyTheme(this);

        super.onCreate(savedInstanceState);

        // 🔥 FAZ O APP OCUPAR TELA TODA (IGUAL AO MENU)
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);

        setContentView(R.layout.bibliotea);

        ImageView imgHome = findViewById(R.id.imageView8);
        Button btnEstraPra = findViewById(R.id.button);
        Button btnContEdu = findViewById(R.id.button4);

        View.OnClickListener voltarMenu = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(BiblioTea.this, Menu.class);
                startActivity(intent);
                finish(); // Fecha a tela atual para não empilhar
            }
        };

        View.OnClickListener abrirEstraPra = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(BiblioTea.this, EstraPra.class);
                startActivity(intent);
            }
        };

        View.OnClickListener abrirContEdu = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(BiblioTea.this, ContEdu.class);
                startActivity(intent);
            }
        };

        if (imgHome != null) imgHome.setOnClickListener(voltarMenu);
        if (btnEstraPra != null) btnEstraPra.setOnClickListener(abrirEstraPra);
        if (btnContEdu != null) btnContEdu.setOnClickListener(abrirContEdu);
    }
}