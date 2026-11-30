package com.example.meumundotea;

import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.os.Bundle;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.SeekBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

public class ModoSen extends AppCompatActivity {

    private AudioManager audioManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeHelper.applyTheme(this);
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.modosen);

        // --- Botão Home (imageView12) ---
        ImageView btnHome = findViewById(R.id.imageView12);
        if (btnHome != null) {
            btnHome.setOnClickListener(v -> {
                Intent intent = new Intent(ModoSen.this, Menu.class);
                startActivity(intent);
                finish();
            });
        }

        // --- Botão de Ativação ---
        Button btnAtivar = findViewById(R.id.btnAtivarSensorial);
        if (btnAtivar != null) {
            boolean isAtivo = ThemeHelper.isSensorialMode(this);
            btnAtivar.setText(isAtivo ? "Desative o Modo Sensorial" : "Ativar Modo Sensorial");

            btnAtivar.setOnClickListener(v -> {
                ThemeHelper.setSensorialMode(this, !isAtivo);
                Intent intent = getIntent();
                intent.addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);
                startActivity(intent);
                finish();
                overridePendingTransition(0, 0);
            });
        }

        setupHardwareControls();
    }

    private void setupHardwareControls() {
        SeekBar seekBarBrilho = findViewById(R.id.seekBarBrilho);
        if (seekBarBrilho != null) {
            seekBarBrilho.setMax(100);
            float currentBrightness = getWindow().getAttributes().screenBrightness;
            if (currentBrightness < 0) currentBrightness = 0.7f;
            seekBarBrilho.setProgress((int) (currentBrightness * 100));
            seekBarBrilho.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
                @Override
                public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                    if (fromUser) {
                        float val = Math.max(progress / 100.0f, 0.05f);
                        WindowManager.LayoutParams lp = getWindow().getAttributes();
                        lp.screenBrightness = val;
                        getWindow().setAttributes(lp);
                    }
                }
                @Override public void onStartTrackingTouch(SeekBar seekBar) {}
                @Override public void onStopTrackingTouch(SeekBar seekBar) {}
            });
        }

        SeekBar seekBarSom = findViewById(R.id.seekBarSom);
        if (seekBarSom != null) {
            audioManager = (AudioManager) getSystemService(Context.AUDIO_SERVICE);
            seekBarSom.setMax(audioManager.getStreamMaxVolume(AudioManager.STREAM_MUSIC));
            seekBarSom.setProgress(audioManager.getStreamVolume(AudioManager.STREAM_MUSIC));
            seekBarSom.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
                @Override
                public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                    if (fromUser) {
                        audioManager.setStreamVolume(AudioManager.STREAM_MUSIC, progress, AudioManager.FLAG_SHOW_UI);
                    }
                }
                @Override public void onStartTrackingTouch(SeekBar seekBar) {}
                @Override public void onStopTrackingTouch(SeekBar seekBar) {}
            });
        }
    }
}