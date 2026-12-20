public class Escudo  extends EquipamentoDecorator{
    public Escudo(Personagem personagem){
        super(personagem);
    }
    @Override
    public String getDescricao(){
        return personagem.getDescricao() + ", esta usando a Espada";
    }
    @Override
    public int getAtaque() {
        return personagem.getAtaque();
    }

    @Override
    public int getDefesa(){
        return personagem.getDefesa() + 12;
    }
}
