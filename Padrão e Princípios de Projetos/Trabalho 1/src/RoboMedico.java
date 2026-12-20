public class RoboMedico extends Robo {
        public RoboMedico() {
            this.locomocao = new Rodas();
            this.comunicacao = new Wifi();
            this.acao = new Socorro();
        }
    }