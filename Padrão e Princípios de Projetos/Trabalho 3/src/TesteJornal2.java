public class TesteJornal2 {
    public static void main(String[] args) {
        LeFigaroDigital jornal = new LeFigaroDigital();

        EstrategiaApresentacao resumida = new ApresentacaoResumida();
        EstrategiaApresentacao detalhada = new ApresentacaoDetalhada();
        EstrategiaApresentacao urgente = new ApresentacaoUrgente();

        AppCelular joao = new AppCelular("Joao", resumida, jornal);
        AppTablet maria = new AppTablet("Maria", detalhada, jornal);
        AppWeb carlos = new AppWeb("Carlos", resumida, jornal);
        AppSmartwatch ana = new AppSmartwatch("Ana", urgente, jornal);

        jornal.inscrever(joao);
        jornal.inscrever(maria);
        jornal.inscrever(carlos);
        jornal.inscrever(ana);

        System.out.println("=== Publicando primeira noticia ===");
        jornal.novaNoticia("Eleicoes municipais terao segundo turno em tres capitais.");

        System.out.println();
        System.out.println("=== Alterando estrategia de Joao para detalhada ===");
        joao.setEstrategia(detalhada);

        System.out.println("=== Removendo Carlos da lista de assinantes ===");
        jornal.cancelar(carlos);

        System.out.println();
        System.out.println("=== Publicando segunda noticia ===");
        jornal.novaNoticia("Banco central mantem taxa de juros em reuniao desta semana.");
    }
}
