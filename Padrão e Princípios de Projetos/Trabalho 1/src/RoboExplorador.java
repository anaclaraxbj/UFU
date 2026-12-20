public class RoboExplorador extends Robo {
    public RoboExplorador() {
        this.locomocao = new Esteira();
        this.comunicacao = new Radio();
        this.acao = new Explorar();
    }
}