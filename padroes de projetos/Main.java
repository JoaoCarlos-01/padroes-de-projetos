import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("=== SISTEMA DE PEDIDOS ===");

        System.out.print("Digite o número do pedido: ");
        String pedido = entrada.nextLine();

        System.out.println("\nEscolha a notificação:");
        System.out.println("1 - E-mail");
        System.out.println("2 - SMS");

        int opcao = entrada.nextInt();

        NotificacaoFactory factory;
        EnvioStrategy envio;

        if (opcao == 1) {
            factory = new EmailFactory();
            envio = new EnvioEmail();

        } else if (opcao == 2) {
            factory = new SMSFactory();
            envio = new EnvioSMS();

        } else {
            System.out.println("Opção inválida!");
            entrada.close();
            return;
        }

        Notificacao notificacao = factory.criarNotificacao();

        String mensagem = notificacao.criarMensagem(pedido);

        envio.enviar(mensagem);

        System.out.println("\nPedido processado!");

        entrada.close();
    }
}