public class DocumentoPdf implements Documento {
    private ComponentePdf ferramentaPdf;

    public DocumentoPdf(ComponentePdf ferramentaPdf) {
        this.ferramentaPdf = ferramentaPdf;
    }

    @Override
    public void setConteudo(String conteudo) {
        ferramentaPdf.pdfFixaConteudo(conteudo);
    }

    @Override
    public void desenha() {
        System.out.println("Preparando documento PDF... ");
        ferramentaPdf.pdfPreparaExibicao();
        ferramentaPdf.pdfAtualiza();
        ferramentaPdf.pdfFinalizaExibicao();
    }

    @Override
    public void imprime() {
        System.out.println("Atualizando PDF antes da impressão...");
        ferramentaPdf.pdfAtualiza();
        ferramentaPdf.pdfEnviaImpressora();
    }
}
