public class NotificadorPush implements Notificador {
    @Override
    public void enviar(String mensagem) {
        System.out.println("[Push] Disparando push notification na tela: " + mensagem);
    }
}