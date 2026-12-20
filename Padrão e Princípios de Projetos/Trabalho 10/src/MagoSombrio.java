public class MagoSombrio implements Personagem{
    private String nome;

    public MagoSombrio(String nome){
        this.nome = nome;
    }

    @Override
    public String getDescricao() {
        return "Mago " + nome;
    }

    @Override
    public int getAtaque() {
        return 35;
    }

    @Override
    public int getDefesa() {
        return 10;
    }
}
