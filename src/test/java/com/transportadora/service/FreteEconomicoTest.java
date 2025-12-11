package com.transportadora.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FreteEconomicoTest {

    private final FreteEconomico freteEconomico = new FreteEconomico();

    @Test
    public void calcularFrete_valido() {
        double distancia = 100.0;
        double esperado = 100.0 * 0.50;
        double resultado = freteEconomico.calcularFrete(distancia);
        Assertions.assertEquals(esperado, resultado, 0.0001);
    }

    @Test
    public void calcularFrete_distanciaNegativa_deveLancarException() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            freteEconomico.calcularFrete(-5.0);
        });
    }

    @Test
    public void calcularFrete_distanciaZero_deveLancarException() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            freteEconomico.calcularFrete(0.0);
        });
    }
}