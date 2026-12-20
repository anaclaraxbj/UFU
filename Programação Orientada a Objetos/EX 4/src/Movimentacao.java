class Movimentacao {
    private String descricao;
    private double valor;
    private String tipo; // "C" para Crédito, "D" para Débito

    public Movimentacao(String descricao, double valor, String tipo) {
        this.descricao = descricao;
        this.valor = valor;
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return String.format("%s: R$ %.2f (%s)", descricao, valor, tipo);
    }
}
