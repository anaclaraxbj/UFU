public class Guerreiro implements Personagem{
    private String nome;

    public Guerreiro(String nome){
        this.nome = nome;
    }

    @Override
    public String getDescricao() {
        return "Guerreiro " + nome;
    }

    @Override
    public int getAtaque() {
        return 20;
    }

    @Override
    public int getDefesa() {
        return 15;
    }
}
