package com.transportadora.service;

import org.springframework.stereotype.Component;

@Component("expresso")
public class FreteExpresso implements CalculadoraFrete {

    private static final double VALOR_POR_KM = 0.80;
    private static final double TAXA_FIXA = 5.00;

    @Override
    public double calcularFrete(double distancia) {
        return (distancia * VALOR_POR_KM) + TAXA_FIXA;
    }
}