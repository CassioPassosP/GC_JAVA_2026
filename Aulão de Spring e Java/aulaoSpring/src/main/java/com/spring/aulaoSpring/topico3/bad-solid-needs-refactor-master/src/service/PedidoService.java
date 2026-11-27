package service;

import model.Pedido;
import repository.PedidoRepository;

import java.util.ArrayList;
import java.util.List;

import static enums.TipoCliente.*;

public class PedidoService {
    private List<Double> itens = new ArrayList<>();
    private ServicoEmailSMTP email = new ServicoEmailSMTP();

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

    public void processar(Pedido pedido) {
        double valorTotal = calcularTotal();

        if (pedido.getTipoCliente().equals(COMUM)) {
            valorTotal = valorTotal * COMUM.getPorcentagem();
        } else if (pedido.getTipoCliente().equals(VIP)) {
            valorTotal = valorTotal * VIP.getPorcentagem();
        } else if (pedido.getTipoCliente().equals(FUNCIONARIO)) {
            valorTotal = valorTotal * FUNCIONARIO.getPorcentagem();
        }

        pedido.setValorFinal(valorTotal);

        PedidoRepository.salvar(pedido);

        email.enviarConfirmacao(pedido.getEmailCliente(), "Pedido confirmado no valor de R$ " + valorTotal);
    }
}
