package service;

import repository.PedidoRepository;

import static enums.TipoCliente.*;

public class ProcessadorDePedidos {

    //calma que n terminei
//    private PedidoRepository banco = new PedidoRepository();
//    private ServicoEmailSMTP email = new ServicoEmailSMTP();
//
//    public void processar(PedidoService service) {
//        double valorTotal = pedido.calcularTotal();
//
//        if (service.tipoCliente.equals(COMUM)) {
//            valorTotal = valorTotal * 0.95;
//        } else if (pedido.tipoCliente.equals(VIP)) {
//            valorTotal = valorTotal * 0.80;
//        } else if (pedido.tipoCliente.equals(FUNCIONARIO)) {
//            valorTotal = valorTotal * 0.50;
//        }
//
//        pedido.valorFinal = valorTotal;
//
//        banco.salvar(pedido);
//
//        email.enviarConfirmacao(pedido.emailCliente, "Pedido confirmado no valor de R$ " + valorTotal);
//    }
}
