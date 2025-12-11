package com.transportadora.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FreteExpressoTest {

    private final FreteExpresso freteExpresso = new FreteExpresso();

    @Test
    public void calcularFrete_valido() {
        double distancia = 50.0;
        double esperado = (50.0 * 0.80) + 10.00;
        double resultado = freteExpresso.calcularFrete(distancia);
        Assertions.assertEquals(esperado, resultado, 0.0001);
    }

    @Test
    public void calcularFrete_distanciaNegativa_deveLancarException() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            freteExpresso.calcularFrete(-1.0);
        });
    }

    @Test
    public void calcularFrete_distanciaZero_deveLancarException() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            freteExpresso.calcularFrete(0.0);
        });
    }
}