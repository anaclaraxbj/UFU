public class DocumentoHtml implements Documento {
    private String conteudo;

    @Override
    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }

    @Override
    public void desenha() {
        System.out.println("[HTML] Desenhando: " + conteudo);
    }

    @Override
    public void imprime() {
        System.out.println("[HTML] Imprimindo: " + conteudo);
    }
}
