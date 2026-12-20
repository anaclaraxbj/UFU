public class ApresentacaoResumida implements EstrategiaApresentacao {
    private static final int TAMANHO_RESUMO = 30;

    @Override
    public String apresentar(String noticia) {
        String resumo = noticia.length() > TAMANHO_RESUMO
                ? noticia.substring(0, TAMANHO_RESUMO)
                : noticia;
        return "RESUMO: " + resumo + "...";
    }
}
