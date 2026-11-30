package com.example.meumundotea;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

public class EstraPra extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // APLICA O TEMA SENSORIAL SE ATIVADO
        ThemeHelper.applyTheme(this);
        
        super.onCreate(savedInstanceState);
        
        // 🔥 FAZ O APP OCUPAR TELA TODA
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);

        setContentView(R.layout.estrapra);

        ImageView imgHome = findViewById(R.id.imageView10);
        ImageView imgBack = findViewById(R.id.imageView11);

        View.OnClickListener voltarMenu = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(EstraPra.this, Menu.class);
                startActivity(intent);
                finish();
            }
        };

        View.OnClickListener voltarEstraPra = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(EstraPra.this, BiblioTea.class);
                startActivity(intent);
                finish();
            }
        };

        if (imgHome != null) imgHome.setOnClickListener(voltarMenu);
        if (imgBack != null) imgBack.setOnClickListener(voltarEstraPra);
    }
}