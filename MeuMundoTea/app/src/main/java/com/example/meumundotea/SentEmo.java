package com.example.meumundotea;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.WindowCompat;

public class SentEmo extends AppCompatActivity {

    private ConstraintLayout layoutPopup;
    private ImageView imageViewPopup;
    private TextView textViewPopup;
    private final Handler handler = new Handler();
    private Runnable runnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeHelper.applyTheme(this);
        super.onCreate(savedInstanceState);

        // 🔥 FAZ O APP OCUPAR A TELA TODA NO EMULADOR
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.sentemo);

        layoutPopup = findViewById(R.id.layout_popup);
        imageViewPopup = findViewById(R.id.imageViewPopup);
        textViewPopup = findViewById(R.id.textViewPopup);

        // Home -> Menu
        View homeBtn = findViewById(R.id.imageView10);
        if (homeBtn != null) {
            homeBtn.setOnClickListener(v -> {
                startActivity(new Intent(SentEmo.this, Menu.class));
                finish();
            });
        }

        // Voltar
        View backBtn = findViewById(R.id.imageView11);
        if (backBtn != null) {
            backBtn.setOnClickListener(v -> finish());
        }

        // Configurar Emoções (Botão, Ícone, Texto, Imagem, Nome)
        setupEmotion(R.id.button12, R.id.imageView22, R.id.textView15, R.drawable.bravo, "Bravo");
        setupEmotion(R.id.button15, R.id.imageView23, R.id.textView16, R.drawable.calma, "Calmo");
        setupEmotion(R.id.button14, R.id.imageView25, R.id.textView13, R.drawable.feliz, "Feliz");
        setupEmotion(R.id.button2, R.id.imageView24, R.id.textView18, R.drawable.triste, "Triste");
        setupEmotion(R.id.button16, R.id.imageView26, R.id.textView14, R.drawable.incomodado, "Incomodado");
        setupEmotion(R.id.button8, R.id.imageView27, R.id.textView17, R.drawable.nojo, "Nojo");

        if (layoutPopup != null) {
            layoutPopup.setOnClickListener(v -> hidePopup());
        }
    }

    private void setupEmotion(int btnId, int imgId, int txtId, int resImg, String name) {
        View.OnClickListener listener = v -> showPopup(resImg, name);
        View btn = findViewById(btnId);
        View img = findViewById(imgId);
        View txt = findViewById(txtId);
        if (btn != null) btn.setOnClickListener(listener);
        if (img != null) img.setOnClickListener(listener);
        if (txt != null) txt.setOnClickListener(listener);
    }

    private void showPopup(int imageResId, String name) {
        if (runnable != null) handler.removeCallbacks(runnable);
        if (imageViewPopup != null) imageViewPopup.setImageResource(imageResId);
        if (textViewPopup != null) textViewPopup.setText(name);
        if (layoutPopup != null) layoutPopup.setVisibility(View.VISIBLE);
        runnable = this::hidePopup;
        handler.postDelayed(runnable, 10000);
    }

    private void hidePopup() {
        if (layoutPopup != null) layoutPopup.setVisibility(View.GONE);
    }
}