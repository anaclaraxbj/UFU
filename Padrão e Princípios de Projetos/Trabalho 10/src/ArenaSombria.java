public class ArenaSombria extends CriadorPersonagem{
    @Override
    public Personagem criarPersonagem(String tipo, String nome) {
        switch (tipo){
            case "guerreirosombrio":
                return new GuerreiroSombrio(nome);
            case "magosombrio":
                return new MagoSombrio(nome);
            case "arqueirosombrio":
                return new ArqueiroSombrio(nome);
            default:
                throw new IllegalArgumentException("Nao foi possivel criar um personagem classico");
        }
    }
}
