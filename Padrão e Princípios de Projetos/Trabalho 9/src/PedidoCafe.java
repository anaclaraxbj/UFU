public class PedidoCafe implements Command{
    protected Cozinheiro cozinheiro;
    public PedidoCafe (Cozinheiro cozinheiro){
        this.cozinheiro=cozinheiro;
    }
    @Override
    public void execute() {
        cozinheiro.prepararCafe();
    }
    @Override
    public void undo() {
        cozinheiro.cancelarCafe();
    }
}
