package service;

public class PedidoDigital extends PedidoService {
    @Override
    public double calcularFrete() {
        throw new UnsupportedOperationException("Produto digital não possui frete!");
    }
}
