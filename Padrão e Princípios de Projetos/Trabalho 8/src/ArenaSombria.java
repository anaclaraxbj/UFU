public class ArenaSombria extends ArenaRPG {
    @Override
    public void executarRitual() {
        System.out.println("Evocar as trevas, intimidar os oponentes, banhar a arena em sombra.");
    }
    @Override
    protected Personagem criarPersonagem(String tipo, String nome) {
        switch (tipo) {
            case "guerreiro":
                return new GuerreiroSombrio(nome);
            case "mago":
                return new MagoSombrio(nome);
            case "arqueiro":
                return new ArqueiroSombrio(nome);
            case "monstro":
                return new MonstroAdaptado(nome, new MonstroAntigo());
            default:
                throw new IllegalArgumentException("Tipo de personagem desconhecido: " + tipo);
        }
    }
}