package com.transportadora.model;

public class ResultadoFrete {

    private String tipoFrete;
    private double distancia;
    private double valorFinal;

    public ResultadoFrete() { }

    public ResultadoFrete(String tipoFrete, double distancia, double valorFinal) {
        this.tipoFrete = tipoFrete;
        this.distancia = distancia;
        this.valorFinal = valorFinal;
    }

    public String getTipoFrete() {
        return tipoFrete;
    }

    public void setTipoFrete(String tipoFrete) {
        this.tipoFrete = tipoFrete;
    }

    public double getDistancia() {
        return distancia;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    public double getValorFinal() {
        return valorFinal;
    }

    public void setValorFinal(double valorFinal) {
        this.valorFinal = valorFinal;
    }
}