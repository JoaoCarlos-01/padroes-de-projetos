public class EnvioSMS implements EnvioStrategy {

    public void enviar(String mensagem) {
        System.out.println("Enviando SMS...");
        System.out.println(mensagem);
    }
}