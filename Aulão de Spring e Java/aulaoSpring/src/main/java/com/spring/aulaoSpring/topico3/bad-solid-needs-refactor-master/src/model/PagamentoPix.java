package model;

public class PagamentoPix implements MeioDePagamento {
    @Override
    public void pagar() {
        System.out.println("QR Code PIX gerado com sucesso.");
    }

}
