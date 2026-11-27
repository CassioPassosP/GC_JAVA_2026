import model.Pedido;
import service.PedidoService;

import java.util.Collections;

import static enums.TipoCliente.COMUM;
import static enums.TipoCliente.VIP;

public class SistemaPedidos {
    public static void main(String[] args) {
        PedidoService service = new PedidoService();

        Pedido pedido1 = new Pedido();
        pedido1.setTipoCliente(VIP);
        pedido1.setEmailCliente("ana@email.com");
        pedido1.setItens(Collections.singletonList(100.0));
        service.processar(pedido1);

        System.out.println(pedido1);

        Pedido pedido2 = new Pedido();
        pedido2.setTipoCliente(COMUM);
        pedido2.setEmailCliente("carlos@email.com");
        pedido2.setItens(Collections.singletonList(50.0));
        service.processar(pedido2);

        System.out.println(pedido2);
    }
}