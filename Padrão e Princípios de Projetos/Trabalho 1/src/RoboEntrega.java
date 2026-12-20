public class RoboEntrega extends Robo {
        public RoboEntrega() {
            this.locomocao = new Rodas();
            this.comunicacao = new Wifi();
            this.acao = new Entregar();
        }
    }