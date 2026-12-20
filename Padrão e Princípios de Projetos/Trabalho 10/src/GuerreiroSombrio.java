public class GuerreiroSombrio implements Personagem{
    private String nome;

    public GuerreiroSombrio(String nome){
        this.nome = nome;
    }

    @Override
    public String getDescricao() {
        return "Guerreiro " + nome;
    }

    @Override
    public int getAtaque() {
        return 25;
    }

    @Override
    public int getDefesa() {
        return 20;
    }
}
