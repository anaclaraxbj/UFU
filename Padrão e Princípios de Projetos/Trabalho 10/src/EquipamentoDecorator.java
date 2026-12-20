abstract class EquipamentoDecorator implements Personagem{
    protected Personagem personagem;

    public EquipamentoDecorator(Personagem personagem){
        this.personagem = personagem;
    }

    @Override
    public String getDescricao() {
        return personagem.getDescricao();
    }

    @Override
    public int getAtaque() {
        return personagem.getAtaque();
    }

    @Override
    public int getDefesa() {
        return personagem.getDefesa();
    }
}
