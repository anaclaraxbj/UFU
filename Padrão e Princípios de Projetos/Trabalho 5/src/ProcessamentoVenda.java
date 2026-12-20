public abstract class ProcessamentoVenda {
    protected Vendedor vendedor;
    protected Documento documento;

    public ProcessamentoVenda(Vendedor vendedor, Documento documento) {
        this.vendedor = vendedor;
        this.documento = documento;
    }

    // Template Method: sequencia fixa, nao pode ser alterada pelas subclasses
    public final void executarVenda(String veiculo, double preco) {
        prepararVenda();

        double precoFinal = vendedor.calcularPrecoFinal(preco);

        vendedor.concluirVenda(veiculo, precoFinal);

        String conteudo = "Comprovante - Veiculo: " + veiculo + " - Preco final: " + precoFinal;
        documento.setConteudo(conteudo);
        documento.desenha();
        documento.imprime();
    }

    // Hook obrigatorio: unico ponto que varia por heranca
    protected abstract void prepararVenda();
}
