public class AppCelular implements AssinanteApp {
    private String usuario;
    private EstrategiaApresentacao estrategia;
    private JornalDigital jornal;

    public AppCelular(String usuario, EstrategiaApresentacao estrategia, JornalDigital jornal) {
        this.usuario = usuario;
        this.estrategia = estrategia;
        this.jornal = jornal;
    }

    public void setEstrategia(EstrategiaApresentacao estrategia) {
        this.estrategia = estrategia;
    }

    @Override
    public void atualizar() {
        String noticia= jornal.getNoticia();
        String texto = estrategia.apresentar(noticia);
        System.out.println(usuario + " (AppCelular): " + texto);
    }
}
