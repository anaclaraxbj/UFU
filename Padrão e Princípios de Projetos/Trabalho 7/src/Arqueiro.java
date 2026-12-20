public class Arqueiro extends Personagem {
    public Arqueiro(String nome) {
        super(nome, 90);
    }

    @Override
    public void atacar() {
        System.out.println("[Arqueiro] Utiliza o arco!");
        estrategiaAtaque.atacar(getNome());
    }
}
