package service;

import repository.PedidoRepository;

import java.util.ArrayList;
import java.util.List;

public class PedidoService {
    private List<Double> itens = new ArrayList<>();

    private PedidoRepository repository;

    public double calcularTotal() {
        double soma = 0;
        for (Double preco : itens) {
            soma += preco;
        }
        return soma + calcularFrete();
    }

    public double calcularFrete() {
        return 25.00;
    }
}
