public class Espada extends EquipamentoDecorator{
    public Espada(Personagem personagem){
        super(personagem);
    }
    @Override
    public String getDescricao(){
        return personagem.getDescricao() + ", esta usando a Espada";
    }
    @Override
    public int getAtaque() {
        return personagem.getAtaque() + 10;
    }

    @Override
    public int getDefesa(){
        return personagem.getDefesa();
    }
}
