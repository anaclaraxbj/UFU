interface Documento {
    void setConteudo(String conteudo);
    void desenha();
    void imprime();
}

class ComponentePdf {
    public void pdfFixaConteudo(String conteudo) {
        System.out.println("Conteudo PDF: " + conteudo);
    }

    public void pdfPreparaExibicao() {
        System.out.println("Preparando exibicao PDF");
    }

    public void pdfAtualiza() {
        System.out.println("Atualizando PDF");
    }

    public void pdfFinalizaExibicao() {
        System.out.println("Finalizando exibicao PDF");
    }

    public void pdfEnviaImpressora() {
        System.out.println("Imprimindo PDF");
    }
}

public class DocumentoPdf {
    private ComponentePdf ferramentaPdf;
    public DocumentoPdf(){
        ferramentaPdf = new ComponentePdf();
    }
    public void setConteudo(String conteudo){
        ferramentaPdf.pdfFixaConteudo(conteudo);
    }
    public void desenha(){
        ferramentaPdf.pdfPreparaExibicao();
        ferramentaPdf.pdfAtualiza();
        ferramentaPdf.pdfFinalizaExibicao();
    }
    public void imprime(){
        ferramentaPdf.pdfEnviaImpressora();
    }
}
