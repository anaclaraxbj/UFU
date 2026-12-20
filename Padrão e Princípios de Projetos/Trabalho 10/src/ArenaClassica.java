public class ArenaClassica extends CriadorPersonagem{
    @Override
    public Personagem criarPersonagem(String tipo, String nome) {
        switch (tipo){
            case "guerreiro":
                return new Guerreiro(nome);
            case "mago":
                return new Mago(nome);
            case "arqueiro":
                return new Arqueiro(nome);
            default:
                throw new IllegalArgumentException("Nao foi possivel criar um personagem classico");
        }
    }
}
