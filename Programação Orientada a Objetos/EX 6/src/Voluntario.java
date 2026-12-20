public class Voluntario extends Participante {
    private String atividade;

    public Voluntario(String n, Evento e, String p) {
        super(n, e);
        this.atividade = p;
    }

    @Override
    public String getCertificado() {
        return super.getCertificado() + ". Tendo auxiliado na atividade: "
                + this.atividade;
    }

    public String getAtividade() {
        return this.atividade;
    }
}

