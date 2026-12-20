public class VendaOnline extends ProcessamentoVenda {
    public VendaOnline(Vendedor vendedor, Documento documento) {
        super(vendedor, documento);
    }

    @Override
    protected void prepararVenda() {
        System.out.println("Verificando identidade do comprador");
        System.out.println("Identidade confirmada! Preparando venda online... ");
    }
}
