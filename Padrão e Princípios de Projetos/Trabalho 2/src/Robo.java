abstract class Robo {

    final public void executarMissao(){
        if (deveGerarRelatorio()) {
            gerarRelatorio();
        }
        iniciarSistemas();
        locomover();
        comunicar();
        executarAcao();
        finalizarMissao();

    }
    public void iniciarSistemas(){
        System.out.println("Iniciando sistemas");

    }
    public void gerarRelatorio(){
        System.out.println("Gerando o relatório da missão: ");
    }
    public boolean deveGerarRelatorio(){ return true;}
    abstract void locomover();
    abstract void comunicar();
    abstract void executarAcao();
    public void finalizarMissao(){
        System.out.println("Finalizando Missao!");

    }
}
