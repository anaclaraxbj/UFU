public class Financeiro implements ObservadorVenda {
    private Vendedor vendedor;

    public Financeiro(Vendedor vendedor) {
        this.vendedor = vendedor;
    }

    @Override
    public void atualizar() {
        System.out.println("Financeiro notificado: " + vendedor.getUltimoVeiculoVendido()
                + " (preco final: " + vendedor.getUltimoPrecoFinal() + ")");
    }
}
