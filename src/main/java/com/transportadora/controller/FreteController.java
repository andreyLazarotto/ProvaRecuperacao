package com.transportadora.controller;

import com.transportadora.model.Pedido;
import com.transportadora.model.ResultadoFrete;
import com.transportadora.service.FreteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.*;

@RestController
@RequestMapping("/api/fretes")
public class FreteController {

    private final FreteService freteService;

    public FreteController(FreteService freteService) {
        this.freteService = freteService;
    }

    @PostMapping("/calcular")
    public ResponseEntity<?> calcular(@RequestBody Pedido pedido) {
        try {
            if (pedido == null) {
                Map<String, String> erro = new HashMap<>();
                erro.put("erro", "Requisição inválida.");
                return ResponseEntity.badRequest().body(erro);
            }
            if (pedido.getDistancia() <= 0) {
                Map<String, String> erro = new HashMap<>();
                erro.put("erro", "Distância deve ser maior que zero.");
                return ResponseEntity.badRequest().body(erro);
            }

            ResultadoFrete resultado = freteService.calcular(
                    pedido.getTipoFrete(),
                    pedido.getDistancia()
            );

            return ResponseEntity.ok(resultado);

        } catch (IllegalArgumentException e) {

            Map<String, String> erro = new HashMap<>();
            erro.put("erro", e.getMessage());
            return ResponseEntity.badRequest().body(erro);

        } catch (IOException e) {

            Map<String, String> erro = new HashMap<>();
            erro.put("erro", "Erro ao gravar log: " + e.getMessage());
            return ResponseEntity.status(500).body(erro);

        } catch (Exception e) {

            Map<String, String> erro = new HashMap<>();
            erro.put("erro", "Erro interno: " + e.getMessage());
            return ResponseEntity.status(500).body(erro);
        }
    }

    @GetMapping("/tabela")
    public ResponseEntity<List<Map<String, String>>> tabela() {

        List<Map<String, String>> tabela = new ArrayList<>();

        Map<String, String> economico = new HashMap<>();
        economico.put("tipo", "economico");
        economico.put("descricao", "Econômico — R$0,50 por km");

        Map<String, String> expresso = new HashMap<>();
        expresso.put("tipo", "expresso");
        expresso.put("descricao", "Expresso — R$0,80 por km + taxa fixa R$5,00");

        tabela.add(economico);
        tabela.add(expresso);

        return ResponseEntity.ok(tabela);
    }
}
//