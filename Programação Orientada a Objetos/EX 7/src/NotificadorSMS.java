public class NotificadorSMS implements Notificador {
    @Override
    public void enviar(String mensagem) {
        System.out.println("[SMS] Enviando SMS para o dispositivo: " + mensagem);
    }
}