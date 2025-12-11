package com.transportadora.service;

import org.springframework.stereotype.Component;

@Component("economico")
public class FreteEconomico implements CalculadoraFrete {

    private static final double VALOR_POR_KM = 0.50;

    @Override
    public double calcularFrete(double distancia) {
        return distancia * VALOR_POR_KM;
    }
}