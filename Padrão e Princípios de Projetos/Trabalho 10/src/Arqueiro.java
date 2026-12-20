public class Arqueiro implements Personagem{
    private String nome;

    public Arqueiro(String nome){
        this.nome = nome;
    }

    @Override
    public String getDescricao() {
        return "Mago " + nome;
    }

    @Override
    public int getAtaque() {
        return 10;
    }

    @Override
    public int getDefesa() {
        return 1;
    }
}
