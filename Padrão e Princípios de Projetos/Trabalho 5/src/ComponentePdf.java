public class ComponentePdf {
    private String conteudo;

    public void pdfFixaConteudo(String conteudo) {
        this.conteudo = conteudo;
        System.out.println("[PDF legado] pdfFixaConteudo: " + conteudo);
    }

    public void pdfPreparaExibicao() {
        System.out.println("[PDF legado] pdfPreparaExibicao");
    }

    public void pdfAtualiza() {
        System.out.println("[PDF legado] pdfAtualiza");
    }

    public void pdfFinalizaExibicao() {
        System.out.println("[PDF legado] pdfFinalizaExibicao");
    }

    public void pdfEnviaImpressora() {
        System.out.println("[PDF legado] pdfEnviaImpressora: " + conteudo);
    }
}
