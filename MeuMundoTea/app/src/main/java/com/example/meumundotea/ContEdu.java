package com.example.meumundotea;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import androidx.core.view.WindowCompat;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class ContEdu extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeHelper.applyTheme(this);
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.contedu);

        // --- Botões de Navegação ---
        ImageView imgHome = findViewById(R.id.imageView10);
        ImageView imgBack = findViewById(R.id.imageView11);

        if (imgHome != null) imgHome.setOnClickListener(v -> {
            startActivity(new Intent(ContEdu.this, Menu.class));
            finish();
        });
        if (imgBack != null) imgBack.setOnClickListener(v -> {
            startActivity(new Intent(ContEdu.this, BiblioTea.class));
            finish();
        });

        // --- Configuração dos Livros (TextViews e Imagens) ---
        
        // 1. Retratos do Autismo
        setupPdfLink(R.id.textView10, R.id.imageView13, "retratobrasil.pdf");
        
        // 2. Direito das Pessoas
        setupPdfLink(R.id.textView11, R.id.imageView14, "direitodaspessoas.pdf");
        
        // 3. Autismo Guia Prático
        setupPdfLink(R.id.textView7, R.id.imageView15, "guiapratico.pdf");
    }

    private void setupPdfLink(int textId, int imgId, String fileName) {
        View.OnClickListener listener = v -> openPdfFromAssets(fileName);
        
        TextView txt = findViewById(textId);
        ImageView img = findViewById(imgId);
        
        if (txt != null) txt.setOnClickListener(listener);
        if (img != null) img.setOnClickListener(listener);
    }

    private void openPdfFromAssets(String fileName) {
        try {
            File file = new File(getCacheDir(), fileName);
            
            // Copia o arquivo do assets para o cache para permitir que apps externos abram
            InputStream is = getAssets().open(fileName);
            FileOutputStream os = new FileOutputStream(file);
            byte[] buffer = new byte[1024];
            int read;
            while ((read = is.read(buffer)) != -1) {
                os.write(buffer, 0, read);
            }
            os.flush(); os.close(); is.close();

            Uri uri = FileProvider.getUriForFile(this, getPackageName() + ".fileprovider", file);
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setDataAndType(uri, "application/pdf");
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            startActivity(Intent.createChooser(intent, "Abrir livro com..."));

        } catch (IOException e) {
            Toast.makeText(this, "Erro: Arquivo '" + fileName + "' não encontrado nos assets!", Toast.LENGTH_LONG).show();
        }
    }
}