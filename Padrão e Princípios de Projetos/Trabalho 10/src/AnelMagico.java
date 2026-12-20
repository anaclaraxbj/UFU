public class AnelMagico  extends EquipamentoDecorator{
    public AnelMagico(Personagem personagem){
        super(personagem);
    }
    @Override
    public String getDescricao(){
        return personagem.getDescricao() + ", esta usando a Espada";
    }
    @Override
    public int getAtaque() {
        return personagem.getAtaque() + 5;
    }

    @Override
    public int getDefesa(){
        return personagem.getDefesa() + 5;
    }
}
