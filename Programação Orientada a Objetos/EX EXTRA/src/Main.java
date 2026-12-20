
// Classe Main para testar as operações [cite: 112]
public class Main {
    public static void main(String[] args) {
        Loja loja = new Loja();

        // a) bola com 20 itens a R$ 25,00 e b) tênis com 10 itens a R$ 100,00 [cite: 112, 113]
        loja.adicionarProduto(new Produto("bola", 20, 25.00));
        loja.adicionarProduto(new Produto("tênis", 10, 100.00));

        // Venda de 10 bolas e 3 tênis [cite: 114]
        double totalBolas = loja.solicitarVenda("bola", 10);
        double totalTenis = loja.solicitarVenda("tênis", 3);
        System.out.println("Total venda bolas: R$ " + totalBolas);
        System.out.println("Total venda tênis: R$ " + totalTenis);

        // Reposição de 5 bolas [cite: 115]
        loja.solicitarReposicao("bola", 5);

        // Mostrar o estoque dos produtos [cite: 116]
        loja.imprimirEstoque();
    }
}