interface Command {
    void execute();
    void undo();
}
class Projetor {
    public void ligar() {
        System.out.println("Projetor ligado");
    }
    public void desligar() {
        System.out.println("Projetor desligado");
    }
}
class LigarProjetorCommand implements Command {
    private Projetor projetor;
    public LigarProjetorCommand(Projetor projetor) {
        this.projetor = projetor;
    }
    public void execute() {
        projetor.ligar();
    }
    public void undo() {
        projetor.desligar();
    }
}
class ControleSala {
    private Command comando;
    private Command ultimoComando;
    public void setComando(Command comando) {
        this.comando = comando;
    }
    public void pressionarBotao() {
        comando.execute();
        ultimoComando = comando;
    }
    public void desfazer() {
        if (ultimoComando != null)
            ultimoComando.undo();
    }
}

public class Programa {
    public static void main (String[] args){
        Projetor projetor = new Projetor();
        LigarProjetorCommand ligarProjetor = new LigarProjetorCommand(projetor);
        ControleSala controleSala = new ControleSala();
        controleSala.setComando(ligarProjetor);
        controleSala.pressionarBotao();
        controleSala.desfazer();
    }
}
