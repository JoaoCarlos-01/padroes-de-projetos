public class Email implements Notificacao {

    public String criarMensagem(String pedido) {
        return "E-mail: Seu pedido " + pedido + " foi realizado!";
    }
}