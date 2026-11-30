package com.example.meumundotea;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

public class Sons extends AppCompatActivity {

    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeHelper.applyTheme(this);
        super.onCreate(savedInstanceState);

        // 🔥 FAZ O APP NO EMULADOR OCUPAR A TELA TODA (SEM BARRAS BRANCAS)
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.sons);

        // Home -> Menu
        View btnHome = findViewById(R.id.imageView10);
        if (btnHome != null) {
            btnHome.setOnClickListener(v -> {
                Intent intent = new Intent(Sons.this, Menu.class);
                startActivity(intent);
                finish();
            });
        }

        // Voltar
        View btnVoltar = findViewById(R.id.imageView11);
        if (btnVoltar != null) {
            btnVoltar.setOnClickListener(v -> finish());
        }

        // Mapeamento dos sons (Ativa em todos os elementos do conjunto)
        setupSoundSource(R.id.button12, R.id.textView15, R.id.imageView18, R.raw.chuva);
        setupSoundSource(R.id.button14, R.id.textView13, R.id.imageView19, R.raw.onda);
        setupSoundSource(R.id.button15, R.id.textView16, R.id.imageView21, R.raw.aguacorrente);
        setupSoundSource(R.id.button16, R.id.textView14, R.id.imageView20, R.raw.floresta);
    }

    private void setupSoundSource(int btnId, int txtId, int imgId, int soundRes) {
        View.OnClickListener listener = v -> playSound(soundRes);
        View btn = findViewById(btnId);
        View txt = findViewById(txtId);
        View img = findViewById(imgId);
        if (btn != null) btn.setOnClickListener(listener);
        if (txt != null) txt.setOnClickListener(listener);
        if (img != null) img.setOnClickListener(listener);
    }

    private void playSound(int soundRes) {
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        mediaPlayer = MediaPlayer.create(this, soundRes);
        if (mediaPlayer != null) {
            mediaPlayer.start();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}