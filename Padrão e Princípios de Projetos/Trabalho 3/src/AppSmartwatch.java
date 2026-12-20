public class AppSmartwatch implements AssinanteApp{
    private String usuario;
    private EstrategiaApresentacao estrategia;
    private JornalDigital jornal;

    public AppSmartwatch(String usuario, EstrategiaApresentacao estrategia, JornalDigital jornal){
        this.usuario= usuario;
        this.estrategia= estrategia;
        this.jornal = jornal;
    }

    public void atualizar(){
        String noticia= jornal.getNoticia();
        String texto= estrategia.apresentar(noticia);
        System.out.println(usuario + " (App Smartwatch): " + texto);

    }

}
