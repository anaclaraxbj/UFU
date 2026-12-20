public class PedidoFactory {
    public Command criarPedido(String tipo, Cozinheiro cozinheiro) {
        if (tipo == null) {
            throw new IllegalArgumentException("O tipo de pedido nao pode ser nulo.");
        }
        switch (tipo.toLowerCase()) {
            case "cafe":
                return new PedidoCafe(cozinheiro);
            case "cha":
                return new PedidoCha(cozinheiro);
            case "chocolate":
                return new PedidoChocolate(cozinheiro);
            default:
                throw new IllegalArgumentException("O tipo de pedido desconhecido.");
        }
    }
}
