public class EnvioEmail implements EnvioStrategy {

    public void enviar(String mensagem) {
        System.out.println("Enviando e-mail...");
        System.out.println(mensagem);
    }
}