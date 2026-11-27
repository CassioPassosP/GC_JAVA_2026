package repository;

import model.Pedido;

import java.util.ArrayList;
import java.util.List;

public class PedidoRepository {
    private static List<Pedido> pedidos = new ArrayList<>();

    public static List<Pedido> getPedidos() {
        return pedidos;
    }

    public static void setPedidos(List<Pedido> pedidos) {
        PedidoRepository.pedidos = pedidos;
    }

    public void salvar() {
        System.out.println("Salvando pedido no MySQL...");
    }
}
