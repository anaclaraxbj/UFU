import java.util.ArrayList;
import java.util.List;
// Classe Loja
class Loja {
    private List<Produto> produtos = new ArrayList<>();

    public void adicionarProduto(Produto p) {
        produtos.add(p);
    }

    private Produto buscarProduto(String descricao) {
        for (Produto p : produtos) {
            if (p.getDescricao().equalsIgnoreCase(descricao)) {
                return p;
            }
        }
        return null;
    }

    // Solicitar venda [cite: 105, 106]
    public double solicitarVenda(String descricao, int quantidade) {
        Produto p = buscarProduto(descricao);
        if (p != null) {
            return p.efetuarVenda(quantidade);
        }
        System.out.println("Produto não encontrado: " + descricao);
        return 0.0;
    }

    // Solicitar reposição [cite: 107, 108]
    public void solicitarReposicao(String descricao, int quantidade) {
        Produto p = buscarProduto(descricao);
        if (p != null) {
            p.efetuarReposicao(quantidade);
        } else {
            System.out.println("Produto não encontrado: " + descricao);
        }
    }

    // Solicitar quantidade em estoque [cite: 109]
    public int solicitarQuantidadeEstoque(String descricao) {
        Produto p = buscarProduto(descricao);
        if (p != null) {
            return p.getQuantidadeEstoque();
        }
        return 0;
    }

    // Imprimir tabela de preços [cite: 110]
    public void imprimirTabelaPrecos() {
        System.out.println("\n--- Tabela de Preços ---");
        for (Produto p : produtos) {
            System.out.println(p.getDescricao() + ": R$ " + String.format("%.2f", p.getPrecoUnitario()));
        }
    }

    // Imprimir o estoque de todos os produtos [cite: 111]
    public void imprimirEstoque() {
        System.out.println("\n--- Estoque da Loja ---");
        for (Produto p : produtos) {
            System.out.println(p.getDescricao() + ": " + p.getQuantidadeEstoque() + " unidades");
        }
    }
}
