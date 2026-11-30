package com.example.meumundotea;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;

import java.util.ArrayList;
import java.util.List;

public class UnidSau extends AppCompatActivity implements OnMapReadyCallback {

    private GoogleMap mMap;
    private TextView txtPostoNome, txtAbertoInfo;
    private TextView txtFluxoVerde, txtFluxoAmarelo, txtFluxoVermelho;
    private List<PostoDeSaude> listaPostos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeHelper.applyTheme(this);
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.unidsau);

        txtPostoNome = findViewById(R.id.txtPostoNome);
        txtAbertoInfo = findViewById(R.id.txtAbertoInfo);
        txtFluxoVerde = findViewById(R.id.txtFluxoVerde);
        txtFluxoAmarelo = findViewById(R.id.txtFluxoAmarelo);
        txtFluxoVermelho = findViewById(R.id.txtFluxoVermelho);

        // --- Botão Home (imageView10) -> Menu ---
        ImageView imgHome = findViewById(R.id.imageView10);
        if (imgHome != null) {
            imgHome.setOnClickListener(v -> {
                Intent intent = new Intent(UnidSau.this, Menu.class);
                startActivity(intent);
                finish();
            });
        }

        // Botão Voltar (imageView11)
        ImageView imgBack = findViewById(R.id.imageView11);
        if (imgBack != null) {
            imgBack.setOnClickListener(v -> finish());
        }

        criarDadosPostos();
    }

    private void criarDadosPostos() {
        listaPostos = new ArrayList<>();
        listaPostos.add(new PostoDeSaude(1, "UBS Vila Lucinda", -23.6429, -46.5295, "Aberto: 24h", "00h-06h|09h-16h|18h-23h"));
        listaPostos.add(new PostoDeSaude(2, "Posto Central TEA", -23.6500, -46.5350, "Aberto: 07h-19h", "07h-10h|11h-15h|16h-19h"));
        listaPostos.add(new PostoDeSaude(3, "AMA Especialidades", -23.6380, -46.5250, "Aberto: 08h-20h", "08h-12h|13h-17h|18h-20h"));
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        mMap = googleMap;
        for (PostoDeSaude posto : listaPostos) {
            LatLng local = new LatLng(posto.getLatitude(), posto.getLongitude());
            Marker marker = mMap.addMarker(new MarkerOptions()
                    .position(local)
                    .title(posto.getNome()));
            if (marker != null) marker.setTag(posto);
        }
        if (!listaPostos.isEmpty()) {
            LatLng start = new LatLng(listaPostos.get(0).getLatitude(), listaPostos.get(0).getLongitude());
            mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(start, 14f));
            atualizarInfoCard(listaPostos.get(0));
        }
        mMap.setOnMarkerClickListener(marker -> {
            PostoDeSaude posto = (PostoDeSaude) marker.getTag();
            if (posto != null) atualizarInfoCard(posto);
            return false;
        });
    }

    private void atualizarInfoCard(PostoDeSaude posto) {
        if (txtPostoNome != null) txtPostoNome.setText(posto.getNome());
        if (txtAbertoInfo != null) txtAbertoInfo.setText(posto.getHorarioFuncionamento());
        String[] fluxos = posto.getListaDeFluxo().split("\\|");
        if (fluxos.length >= 3) {
            if (txtFluxoVerde != null) txtFluxoVerde.setText(fluxos[0]);
            if (txtFluxoAmarelo != null) txtFluxoAmarelo.setText(fluxos[1]);
            if (txtFluxoVermelho != null) txtFluxoVermelho.setText(fluxos[2]);
        }
    }
}