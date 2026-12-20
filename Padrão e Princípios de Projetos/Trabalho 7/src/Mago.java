public class Mago extends Personagem {
    public Mago(String nome) {
        super(nome, 80);
    }

    @Override
    public void atacar() {
        System.out.println("[Mago] Utiliza magia!");
        estrategiaAtaque.atacar(getNome());
    }
}
