public class MonstroAdaptado extends Personagem {
    private MonstroAntigo monstroAntigo;

    public MonstroAdaptado(String nome, MonstroAntigo monstroAntigo) {
        super(nome, 150);
        this.monstroAntigo = monstroAntigo;
    }

    @Override
    public void atacar() {
        monstroAntigo.executarGolpeAntigo();
    }
}
