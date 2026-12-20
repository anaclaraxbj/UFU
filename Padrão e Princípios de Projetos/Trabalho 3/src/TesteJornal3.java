interface AssinanteApp {
    void atualizar(String noticia);
}
interface JornalDigital {
    void inscrever(AssinanteApp a);
    void cancelar(AssinanteApp a);
    void notificar();
}
class AppCelular implements AssinanteApp {
    private String usuario;
    public AppCelular(String usuario) {
        this.usuario = usuario;
    }
    public void atualizar(String noticia) {
        System.out.println(usuario +
                " recebeu no celular: " + noticia);
    }
}
class LeFigaroDigital implements JornalDigital {
    public void inscrever(AssinanteApp a) {
        // implementação omitida
    }
    public void cancelar(AssinanteApp a) {
        // implementação omitida
    }
    public void notificar() {
        // implementação omitida
    }
    public void novaNoticia(String noticia) {
        // implementação omitida
    }
}

public class TesteJornal3 {
    public static void main(String[]args){
        LeFigaroDigital jornal =  new LeFigaroDigital();
        jornal.inscrever(new AppCelular("Ana Clara"));
    }
}
