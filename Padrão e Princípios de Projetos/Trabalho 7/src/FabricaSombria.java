public class FabricaSombria extends FabricaPersonagens{
    public Personagem criarPersonagem(String tipo, String nome){
        switch(tipo){
            case "guerreiro sombrio":
                return new GuerreiroSombrio(nome);
            case "mago sombrio":
                return new MagoSombrio(nome);
            case "arqueiro sombrio":
                return new ArqueiroSombrio(nome);
            default:
                System.out.println("Tipo de personagem desconhecido: "+ tipo);
                return null;
        }
    }
}
