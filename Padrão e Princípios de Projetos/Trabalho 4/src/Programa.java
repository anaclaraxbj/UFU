public class Programa {
    public static void main(String[] args) {
        Vendedor v1 = Vendedor.getInstance();
        v1.setNome("Carlos Mendes");
        v1.setEndereco("Av. Rondon Pacheco, 1500 - Uberlandia/MG");
        v1.setEmail("carlos.mendes@veiculospremium.com");

        Estoque estoque = new Estoque(v1);
        Financeiro financeiro = new Financeiro(v1);

        v1.adicionarObservador(estoque);
        v1.adicionarObservador(financeiro);

        v1.setEstrategia(new DescontoNormal());
        v1.concluirVenda("Veiculo A", 80000.0);

        System.out.println();

        v1.setEstrategia(new DescontoPromocional());
        v1.concluirVenda("Veiculo B", 60000.0);

        System.out.println();

        Vendedor v2 = Vendedor.getInstance();
        v2.setNome("Ana");
        v2.setEndereco("Rua José Pires Defensor, 105 - Uberlandia/MG");
        v2.setEmail("anabarbaresco@ufu.br");

        Auditoria auditoria = new Auditoria(v2);
        v2.adicionarObservador(auditoria);
        v2.setEstrategia(new DescontoFuncionario());
        v2.concluirVenda("Veiculo C", 8888888);

        System.out.println();
        System.out.println("Mesmo vendedor? " + (v1 == v2));
    }
}
