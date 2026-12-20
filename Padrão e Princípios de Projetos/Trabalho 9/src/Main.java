public class Main {
    public static void main(String[] args) {
        Cozinheiro cozinheiro = new Cozinheiro();
        Garcom garcom = new Garcom();
        PedidoFactory pedidoFactory = new PedidoFactory();
        CriadorPedido criadorPedidoCafe = new CriadorCafe();
        CriadorPedido criadorPedidoCha = new CriadorCha();

        System.out.println("--COM SIMPLE FACTORY--");
        Command pedirCafe=pedidoFactory.criarPedido("cafe", cozinheiro);
    System.out.println("Pedindo o cafe:");
        garcom.setPedido(pedirCafe);
        garcom.levarpedido();
        garcom.cancelarUltimoPedido();
    System.out.println(" ");

    Command pedirCha= pedidoFactory.criarPedido("cha",cozinheiro);
        System.out.println("Pedindo o cha:");
        garcom.setPedido(pedirCha);
        garcom.levarpedido();
        garcom.cancelarUltimoPedido();

        System.out.println(" ");

        Command pedirChocolate2= pedidoFactory.criarPedido("chocolate", cozinheiro);
        System.out.println("Pedindo o chocolate:");
        garcom.setPedido(pedirChocolate2);
        garcom.levarpedido();
        garcom.cancelarUltimoPedido();

        System.out.println(" ");
        System.out.println("--COM FACTORY METHOD--");
        Command pedirCafe2= criadorPedidoCafe.criarPedido(cozinheiro);
        System.out.println("Pedindo o cafe:");
        garcom.setPedido(pedirCafe2);
        garcom.levarpedido();
        garcom.cancelarUltimoPedido();
        System.out.println(" ");

        Command pedirCha2= criadorPedidoCha.criarPedido(cozinheiro);
        System.out.println("Pedindo o cha:");
        garcom.setPedido(pedirCha2);
        garcom.levarpedido();
        garcom.cancelarUltimoPedido();

        System.out.println(" ");
        CriadorPedido criadorPedidoChocolate = new CriadorChocolate();
        Command pedirChocolate= criadorPedidoChocolate.criarPedido(cozinheiro);
        System.out.println("Pedindo o chocolate:");
        garcom.setPedido(pedirChocolate);
        garcom.levarpedido();
        garcom.cancelarUltimoPedido();
    }
    }