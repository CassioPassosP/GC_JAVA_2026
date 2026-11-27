package enums;

public enum TipoCliente {
    COMUM(0.95),
    VIP(0.80),
    FUNCIONARIO(0.50);

    private final double porcentagem;

    TipoCliente(double porcentagem) {
        this.porcentagem = porcentagem;
    }

    public double getPorcentagem() {
        return porcentagem;
    }
}
