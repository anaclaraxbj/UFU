public class PedidoCha implements Command{
    public PedidoCha (Cozinheiro cozinheiro){
        this.cozinheiro=cozinheiro;
    }
    protected Cozinheiro cozinheiro;
    @Override
    public void execute() {
        cozinheiro.prepararCha();
    }
    @Override
    public void undo() {
        cozinheiro.cancelarCha();
    }
}
