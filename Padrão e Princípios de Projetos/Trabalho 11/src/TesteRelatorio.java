interface Relatorio {
    String gerar();
}
class RelatorioBasico implements Relatorio {
    public String gerar() {
        return "Relatório de vendas";
    }
}
abstract class DecoradorRelatorio implements Relatorio {
    protected Relatorio relatorio;
    public DecoradorRelatorio(Relatorio relatorio) {
        this.relatorio = relatorio;
    }
}
class ComCabecalho extends DecoradorRelatorio {
    public ComCabecalho(Relatorio relatorio) {
        super(relatorio);
    }
    public String gerar() {
        return "EMPRESA XYZ\n" + relatorio.gerar();
    }
}
class ComAssinatura extends DecoradorRelatorio {
    public ComAssinatura(Relatorio relatorio) {
        super(relatorio);
    }

    public String gerar() {
        return relatorio.gerar() + "\nAssinado digitalmente";
    }
}
class ComData extends DecoradorRelatorio{
    ComData(Relatorio relatorio) {
        super(relatorio);
    }
    public String gerar() {
        return relatorio.gerar() + "Data de emissão: 23/07/2026";
    }
}
public class TesteRelatorio {
    public static void main(String[]args){
        Relatorio relatorioBasico = new RelatorioBasico();
        relatorioBasico = new ComCabecalho(relatorioBasico);
        relatorioBasico = new ComAssinatura(relatorioBasico);
        System.out.println(relatorioBasico.gerar());
    }
}