public class RoboEntrega extends Robo{
    public void locomover(){
        System.out.println("Movendo com rodas");
    }

    public void comunicar(){
        System.out.println("Comunicando por wifi");
    }
    public void executarAcao(){
        System.out.println("Entregando pacote");
    }

    @Override
    public boolean deveGerarRelatorio() {
        return false;
    }
}
