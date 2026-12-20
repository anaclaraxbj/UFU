public class ComandoEquipar implements Comando{
    private Personagem personagem;
    private EquipamentoDecorator equipamento;

    public ComandoEquipar(Personagem p, EquipamentoDecorator e) {
        this.equipamento = e;
        this.personagem = p;
    }
        public void execute (){
        System.out.println("Equipando o personagem- ");
    }
    @Override
    public void undo() {
        System.out.println("Desequipando o personagem- ");
    }
}
