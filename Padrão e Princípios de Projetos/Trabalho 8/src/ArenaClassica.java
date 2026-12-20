public class ArenaClassica extends ArenaRPG {
    @Override
    public void executarRitual() {
        System.out.println("Saudar os combatentes, invocar a plateia e erguer os estandartes!");
    }

    @Override
    protected Personagem criarPersonagem(String tipo, String nome) {
        switch (tipo) {
            case "guerreiro":
                return new Guerreiro(nome);
            case "mago":
                return new Mago(nome);
            case "arqueiro":
                return new Arqueiro(nome);
            case "monstro":
                return new MonstroAdaptado(nome, new MonstroAntigo());
            default:
                throw new IllegalArgumentException("Tipo de personagem desconhecido: " + tipo);
        }
    }
}