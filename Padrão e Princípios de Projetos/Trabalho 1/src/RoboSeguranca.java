public class RoboSeguranca extends Robo {
    public RoboSeguranca() {
        this.locomocao = new Rodas();
        this.comunicacao = new Radio();
        this.acao = new Vigiar();
    }
}