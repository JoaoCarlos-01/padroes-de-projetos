public class SMS implements Notificacao {

    public String criarMensagem(String pedido) {
        return "SMS: Seu pedido " + pedido + " foi realizado!";
    }
}