public class MagoSombrio extends Personagem{

    public MagoSombrio(String nome){
        super(nome,160);
    }

    @Override
    public void atacar(){
        System.out.println("[Mago Sombrio]- Ataca com magia sombria!");
        estrategiaAtaque.atacar(getNome());
    }
}
