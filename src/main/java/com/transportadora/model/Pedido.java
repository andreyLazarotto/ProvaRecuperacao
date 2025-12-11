package com.transportadora.model;

public class Pedido {

    private double distancia;
    private String tipoFrete;

    public Pedido() { }

    public Pedido(double distancia, String tipoFrete) {
        this.distancia = distancia;
        this.tipoFrete = tipoFrete;
    }

    public double getDistancia() {
        return distancia;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    public String getTipoFrete() {
        return tipoFrete;
    }

    public void setTipoFrete(String tipoFrete) {
        this.tipoFrete = tipoFrete;
    }
}