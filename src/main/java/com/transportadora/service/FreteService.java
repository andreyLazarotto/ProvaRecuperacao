package com.transportadora.service;

import com.transportadora.model.ResultadoFrete;
import com.transportadora.util.LogUtil;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Map;

@Service
public class FreteService {

    private final Map<String, CalculadoraFrete> estrategias;

    public FreteService(Map<String, CalculadoraFrete> estrategias) {
        this.estrategias = estrategias;
    }

    public ResultadoFrete calcular(String tipoFrete, double distancia) throws IOException {
        if (tipoFrete == null) {
            throw new IllegalArgumentException("Tipo de frete não informado.");
        }

        CalculadoraFrete calc = estrategias.get(tipoFrete.toLowerCase());
        if (calc == null) {
            throw new IllegalArgumentException("Tipo de frete não suportado: " + tipoFrete);
        }

        if (distancia <= 0) {
            throw new IllegalArgumentException("Distância deve ser maior que zero.");
        }

        double valor = calc.calcularFrete(distancia);

        // log estático
        LogUtil.gravarLog(tipoFrete, distancia, valor);

        return new ResultadoFrete(tipoFrete, distancia, valor);
    }
}