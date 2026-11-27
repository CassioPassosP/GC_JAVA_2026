package model;

import enums.TipoCliente;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private TipoCliente tipoCliente;
    private String emailCliente;
    private List<Double> itens = new ArrayList<>();
    private double valorFinal;

    public Pedido() {
    }

    public Pedido(TipoCliente tipoCliente, String emailCliente, List<Double> itens, double valorFinal) {
        this.tipoCliente = tipoCliente;
        this.emailCliente = emailCliente;
        this.itens = itens;
        this.valorFinal = valorFinal;
    }

    public TipoCliente getTipoCliente() {
        return tipoCliente;
    }

    public void setTipoCliente(TipoCliente tipoCliente) {
        this.tipoCliente = tipoCliente;
    }

    public String getEmailCliente() {
        return emailCliente;
    }

    public void setEmailCliente(String emailCliente) {
        this.emailCliente = emailCliente;
    }

    public List<Double> getItens() {
        return itens;
    }

    public void setItens(List<Double> itens) {
        this.itens = itens;
    }

    public double getValorFinal() {
        return valorFinal;
    }

    public void setValorFinal(double valorFinal) {
        this.valorFinal = valorFinal;
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "tipoCliente=" + tipoCliente +
                ", emailCliente='" + emailCliente + '\'' +
                ", itens=" + itens +
                ", valorFinal=" + valorFinal +
                '}';
    }
}
