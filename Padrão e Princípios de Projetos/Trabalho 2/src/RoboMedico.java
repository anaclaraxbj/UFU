class RoboMedico extends Robo {
    void deslocar(){
        System.out.println("Deslocando rapidamente");
    }

    @Override
    void executarAcao() {
        System.out.println("Prestando socorro");
    }
}
