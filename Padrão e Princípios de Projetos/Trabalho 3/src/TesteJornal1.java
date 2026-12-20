public class TesteJornal1 {
    public static void main(String[] args) {
        LeFigaroDigital jornal = new LeFigaroDigital();

        EstrategiaApresentacao resumida = new ApresentacaoResumida();
        EstrategiaApresentacao detalhada = new ApresentacaoDetalhada();
        EstrategiaApresentacao urgente = new ApresentacaoUrgente();

        AssinanteApp joao = new AppCelular("Joao", resumida, jornal);
        AssinanteApp maria = new AppTablet("Maria", detalhada, jornal);
        AssinanteApp carlos = new AppWeb("Carlos", resumida, jornal);
        AssinanteApp ana =  new AppSmartwatch("Ana", urgente, jornal);

        jornal.inscrever(joao);
        jornal.inscrever(maria);
        jornal.inscrever(carlos);
        jornal.inscrever(ana);

        System.out.println("=== Publicando primeira noticia ===");
        jornal.novaNoticia("Tempestade provoca interrupcoes no transporte ferroviario de Paris.");
    }
}
