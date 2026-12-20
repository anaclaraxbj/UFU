public class PedidoChocolate implements Command{
    protected Cozinheiro cozinheiro;
    public PedidoChocolate (Cozinheiro cozinheiro){
        this.cozinheiro=cozinheiro;
    }
    @Override
    public void execute() {
        cozinheiro.prepararChocolate();
    }
    @Override
    public void undo() {
        cozinheiro.cancelarChocolate();
    }
}
