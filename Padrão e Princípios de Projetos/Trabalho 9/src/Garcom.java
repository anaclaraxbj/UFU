public class Garcom {
    protected Command pedidoAtual;
    protected Command ultimoPedido;

    public void levarpedido(){
        if(pedidoAtual == null){
            System.out.println("Nenhum pedido foi feito!");
        return;
        }
        pedidoAtual.execute();
        ultimoPedido=pedidoAtual;
    }
    public void cancelarUltimoPedido(){
        if(pedidoAtual == null){
            System.out.println("Não ha ultimo pedido");
        return;
        }
        ultimoPedido.undo();
        ultimoPedido=null;
    }

    public void setPedido(Command pedido) {
        this.pedidoAtual = pedido;
    }
}
