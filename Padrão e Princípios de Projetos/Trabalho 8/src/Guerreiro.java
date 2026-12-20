public class Guerreiro extends Personagem {
    public Guerreiro(String nome) {
        super(nome, 120);
    }

    @Override
    public void atacar() {
        System.out.println("[Guerreiro] Ataca com a espada!");
        estrategiaAtaque.atacar(getNome());
    }
}
