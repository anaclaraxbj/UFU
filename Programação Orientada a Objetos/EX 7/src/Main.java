//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Constant c8= new Constant(8);
        Constant c3= new Constant(3);
        Constant c7= new Constant(7);
        Constant c4= new Constant(4);

        Addition ax = new Addition(c8, c3);
        Multiplication mx= new Multiplication(c7, c4);
        Negative nx= new Negative(mx);
        Subtraction sx= new Subtraction(ax, nx);

        System.out.println("==Parte 1==");
        System.out.println("Expressão montada: " + sx);
        System.out.println("Resultado final: " + sx.evaluate());
        System.out.println(" ");

        ServicoAlerta servicoEmail = new ServicoAlerta(new NotificadorEmail());
        ServicoAlerta servicoSMS = new ServicoAlerta(new NotificadorSMS());
        ServicoAlerta servicoPush = new ServicoAlerta(new NotificadorPush());

        System.out.println("==Parte 2==");
        servicoEmail.alertaCritico("Falha grave detectada no Servidor de Produção 01!");
        servicoSMS.alertaCritico("Bloqueio de IP por múltiplas tentativas de login malsucedidas!");
        servicoPush.alertaCritico("Certificado SSL expirará em menos de 48 horas.");
            }
        }