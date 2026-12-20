
// Classe Produto [cite: 102]
class Produto {
    private String descricao;
    private int quantidadeEstoque;
    private double precoUnitario;

    public Produto(String descricao, int quantidadeEstoque, double precoUnitario) {
        this.descricao = descricao;
        this.quantidadeEstoque = quantidadeEstoque;
        this.precoUnitario = precoUnitario;
    }

    public String getDescricao() { return descricao; }
    public int getQuantidadeEstoque() { return quantidadeEstoque; }
    public double getPrecoUnitario() { return precoUnitario; }

    // Efetuar venda e diminuir estoque [cite: 103]
    public double efetuarVenda(int quantidadeVendida) {
        if (quantidadeVendida <= quantidadeEstoque) {
            quantidadeEstoque -= quantidadeVendida;
            return quantidadeVendida * precoUnitario;
        } else {
            System.out.println("Erro: Estoque insuficiente para o produto " + descricao);
            return 0.0;
        }
    }

    // Efetuar reposição [cite: 104]
    public void efetuarReposicao(int quantidadeComprada) {
        quantidadeEstoque += quantidadeComprada;
    }
}
