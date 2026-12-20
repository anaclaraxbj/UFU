public class Mago implements Personagem{
    private String nome;

    public Mago(String nome){
        this.nome = nome;
    }

    @Override
    public String getDescricao() {
        return "Mago " + nome;
    }

    @Override
    public int getAtaque() {
        return 30;
    }

    @Override
    public int getDefesa() {
        return 5;
    }
}
