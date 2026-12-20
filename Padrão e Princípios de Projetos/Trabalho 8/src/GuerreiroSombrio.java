public class GuerreiroSombrio extends Personagem{
    public GuerreiroSombrio(String nome){
        super(nome, 220);
    }

    @Override
    public void atacar() {
        System.out.println("[Guerreiro Sombrio] Ataca com espada venenosa!");
        estrategiaAtaque.atacar(getNome());
    }
}
