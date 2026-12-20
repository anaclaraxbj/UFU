public class ComandoDesequipar implements Comando{
    private Personagem personagem;
    private EquipamentoDecorator equipamento;

    public ComandoDesequipar(Personagem p, EquipamentoDecorator e) {
        this.equipamento = e;
        this.personagem = p;
    }

    @Override
    public void execute() {
        System.out.println("Desequipando o personagem-");
    }
    @Override
    public void undo() {
        System.out.println("Equipando o personagem- ");
    }
}
