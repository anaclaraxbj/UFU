public class ArqueiroSombrio extends Personagem{

    public ArqueiroSombrio(String nome){
        super(nome, 180);
    }
    @Override
    public void atacar(){
        System.out.println("[Arqueiro Sombrio]-  Utiliza o arco venenoso!");
        estrategiaAtaque.atacar(getNome());
    }
}
