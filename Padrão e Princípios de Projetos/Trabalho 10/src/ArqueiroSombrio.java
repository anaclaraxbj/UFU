public class ArqueiroSombrio implements Personagem{
    private String nome;

    public ArqueiroSombrio(String nome){
        this.nome = nome;
    }

    @Override
    public String getDescricao() {
        return "Mago " + nome;
    }

    @Override
    public int getAtaque() {
        return 20;
    }

    @Override
    public int getDefesa() {
        return 3;
    }
}
