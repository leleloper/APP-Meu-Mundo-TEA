package com.example.meumundotea;

public class PostoDeSaude {
    private int id;
    private String nome;
    private double latitude;
    private double longitude;
    private String horarioFuncionamento;
    private String listaDeFluxo;

    public PostoDeSaude(int id, String nome, double latitude, double longitude, String horarioFuncionamento, String listaDeFluxo) {
        this.id = id;
        this.nome = nome;
        this.latitude = latitude;
        this.longitude = longitude;
        this.horarioFuncionamento = horarioFuncionamento;
        this.listaDeFluxo = listaDeFluxo;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public String getHorarioFuncionamento() { return horarioFuncionamento; }
    public String getListaDeFluxo() { return listaDeFluxo; }
}