interface Mensagem {
    void enviar();
}
class MensagemEmail implements Mensagem {
    public void enviar() {
        System.out.println("Enviando mensagem por e-mail");
    }
}
class MensagemSms implements Mensagem {
    public void enviar() {
        System.out.println("Enviando mensagem por SMS");
    }
}
class FabricaMensagem {
    public static Mensagem criar(String tipo) {
        if (tipo.equals("email"))
            return new MensagemEmail();
        else if (tipo.equals("sms"))
            return new MensagemSms();
        else
            throw new IllegalArgumentException("Tipo inválido");
    }
}
abstract class CentralMensagem {
    public void processarEnvio() {
        Mensagem mensagem = criarMensagem();
        mensagem.enviar();
    }
    protected abstract Mensagem criarMensagem();
}
class CentralEmail extends CentralMensagem {
    protected Mensagem criarMensagem() {
        return new MensagemEmail();
    }
}
class CentralSms extends CentralMensagem {
    protected Mensagem criarMensagem() {
    return new MensagemSms();
    }
}
public class TesteFabrica {
    public static void main(String[]args){
        FabricaMensagem fabrica = new FabricaMensagem();
        Mensagem mensagemEmail= fabrica.criar("email");
        mensagemEmail.enviar();
        Mensagem mensagemSMS= fabrica.criar("sms");
        mensagemSMS.enviar();


    }
}