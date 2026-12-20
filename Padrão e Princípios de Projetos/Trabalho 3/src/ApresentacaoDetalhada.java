public class ApresentacaoDetalhada implements EstrategiaApresentacao {
    @Override
    public String apresentar(String noticia) {
        return "DETALHES: " + noticia;
    }
}
