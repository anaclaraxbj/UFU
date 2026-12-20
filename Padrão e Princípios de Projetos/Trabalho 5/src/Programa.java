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

        System.out.println();
        System.out.println("===== Cenario 1a: venda presencial com Documento HTML =====");
        v1.setEstrategia(new DescontoNormal());
        Documento comprovanteHtml = new DocumentoHtml();
        ProcessamentoVenda vendaPresencial = new VendaPresencial(v1, comprovanteHtml);
        vendaPresencial.executarVenda("Veiculo A", 80000.0);

        System.out.println();
        System.out.println("===== Cenario 1b: venda online com Documento PDF (Adapter) =====");
        v1.setEstrategia(new DescontoPromocional());
        ComponentePdf legado = new ComponentePdf();
        Documento comprovantePdf = new DocumentoPdf(legado);
        ProcessamentoVenda vendaOnline = new VendaOnline(v1, comprovantePdf);
        vendaOnline.executarVenda("Veiculo B", 60000.0);

        System.out.println();
        Vendedor v2 = Vendedor.getInstance();
        System.out.println("Mesmo vendedor? " + (v1 == v2));


        System.out.println();
        System.out.println("===== Cenario 2: Financeiro removido antes da proxima venda =====");
        v1.setEstrategia(new DescontoPromocional());
        v1.removerObservador(financeiro);
        vendaPresencial.executarVenda("Veiculo C", 70000.0);

        System.out.println();
        System.out.println("===== Lab 1: Troque o email e realize a venda=====");
        v1.setEmail("carlosmendees.cm@veiculospremium.com");
        vendaOnline.executarVenda("Veículo D", 999991);
        v1.exibir();

        System.out.println();
        System.out.println("===== Lab 2: Desconto Funcionário=====");
        v1.setEstrategia(new DescontoFuncionario());
        v1.concluirVenda("Veículo E", 80000.0);
        v1.notificarObservadores();

        System.out.println();
        System.out.println("===== Lab 3: Auditoria=====");
        Auditoria auditoria = new Auditoria(v1);
        v1.adicionarObservador(auditoria);
        v1.concluirVenda("Veículo F", 30000.0);

        System.out.println();
        System.out.println("===== Lab 4: Venda Online=====");
        vendaOnline.executarVenda("Veiculo F", 30000.0);

        System.out.println();
        System.out.println("===== Lab 5: Exibição do PDF=====");
        vendaOnline.executarVenda("Veiculo E", 80000.0);

        System.out.println();
        System.out.println("===== Lab 6: PDF com identificação=====");
        vendaOnline.executarVenda("Veiculo E", 80000.0);
        ComponentePdf componentePdf2 = new ComponentePdf();
        Documento comprovantePDF2 = new DocumentoPdf(componentePdf2);
        comprovantePDF2.desenha();
        comprovantePDF2.imprime();

        System.out.println();
        System.out.println("===== Lab 7: Troca HTML por PDF=====");

        System.out.println();
        System.out.println("===== Lab 8: Tradução de operações para impressão PDF=====");
        vendaOnline.executarVenda("Veículo D", 999991);
    }
}
