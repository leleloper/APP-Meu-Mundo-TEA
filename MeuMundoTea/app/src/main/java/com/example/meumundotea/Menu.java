package com.example.meumundotea;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

public class Menu extends AppCompatActivity {

    private boolean isSensorialAtStart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        isSensorialAtStart = ThemeHelper.isSensorialMode(this);
        ThemeHelper.applyTheme(this);
        
        super.onCreate(savedInstanceState);

        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.menu);

        // Configuração dos Botões
        setupButton(R.id.button10, R.id.imageView4, R.id.textView, BiblioTea.class);
        setupButton(R.id.button3, R.id.imageView5, R.id.textView5, ModoSen.class);
        setupButton(R.id.button13, R.id.imageView9, R.id.textView4, Funcio.class); // 🔥 LINK PARA FUNCIONALIDADES
        setupButton(R.id.button11, R.id.imageView6, R.id.textView3, UnidSau.class);
    }

    private void setupButton(int btnId, int imgId, int txtId, Class<?> target) {
        View.OnClickListener listener = v -> {
            Intent intent = new Intent(Menu.this, target);
            startActivity(intent);
        };
        
        View btn = findViewById(btnId);
        View img = findViewById(imgId);
        View txt = findViewById(txtId);

        if (btn != null) btn.setOnClickListener(listener);
        if (img != null) img.setOnClickListener(listener);
        if (txt != null) txt.setOnClickListener(listener);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (isSensorialAtStart != ThemeHelper.isSensorialMode(this)) {
            Intent intent = getIntent();
            intent.addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);
            finish();
            overridePendingTransition(0, 0);
            startActivity(intent);
            overridePendingTransition(0, 0);
        }
    }
}