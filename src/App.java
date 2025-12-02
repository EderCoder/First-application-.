import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
public class App {
    public static void main(String[] args) {
        Scanner nome = new Scanner(System.in);
        double renda = new Random().nextInt(10000) ;
        String continuar = "sim";
        ArrayList<String> historico = new
                ArrayList<>();

        System.out.println("""
                    Olá seja bem vindo(a) ao banco do Tigre!
                    Vamos começar com o seu nome, digite
                    ele para acessar a sua conta e seu extrato! 
                    """);
        String usuario = nome.nextLine();
        String mensgaem = """
                    ***************************
                    Nome:             %s    
                    Tipo de conta:    Corrente
                    Saldo atual:      R$ %.2f
                    ***************************
                    """.formatted(usuario, renda);
        while (continuar.equalsIgnoreCase("sim")) {
            System.out.println(mensgaem);
            System.out.println("Olá " + usuario + " agora que está loggado, o que voçe deseja?");

            String tabela = """
                    1: Consultar seus saldos.
                    2: Receber um valor.
                    3: Transferir valor.
                    4: Terminar operações.
                    """;

            System.out.println(tabela);

            int opção = nome.nextInt();
            while (opção > 4) {
                System.out.println("Por favor, responda uma das opções predeterminadas.");
                opção = nome.nextInt();
                if (continuar.equalsIgnoreCase("sim")) {
                    continue;
                }
            }

switch (opção){

            case 1:
                System.out.println("Voçe recebeu um pix de R$" + renda / 2 + " do Tigrinho (Ele soltou a carta)");
                System.out.println("Voçe recebeu um pix de R$" + renda / 2 + " da sua mãe");
                System.out.println("Movimentações mais recentes:");
                for (String movimentações : historico){
                    System.out.println(movimentações);
                }
                System.out.println("Seu saldo atual é de R$"+renda);
                System.out.println("Voçe deseja realizar mais operações? Digite sim ou não");
                nome.nextLine();
                continuar = nome.nextLine();
            break;

            case 2:
                double recebidos;
                while (true){
                    System.out.println("Digite o valor que voçe quer receber na sua conta:");
                    recebidos = nome.nextDouble();
                    if (recebidos > 5000){
                        System.out.println("Voçe não pode receber mais que 5000 por dia.");
                    } else if (recebidos==0) {
                        System.out.println("Voçe não digitou nenhum valor, tente novamente.");
                    } else {
                        break;
                    }
                }
                System.out.println("Digite quem vai te enviar esse valor:");
                nome.nextLine();
                String pagador = nome.nextLine();
                System.out.println("Voçe recebeu R$"+recebidos+" de "+pagador);
                renda += recebidos;
                historico.add("Voçe recebeu R$"+recebidos+" de "+pagador);
                System.out.println("Voçe deseja realizar mais operações? Digite sim ou não");
                continuar = nome.nextLine();
                   break;

            case 3:
                double transferencia;
                while (true){
                    System.out.println("Digite aqui o valor que voçe quer transferir:");
                    transferencia = nome.nextDouble();
                    if (transferencia > renda){
                        System.out.println("Voçe não pode transferir um valor maior que a sua renda, tente novamente");
                    } else if (transferencia == 0){
                        System.out.println("Voçe não inseriu nenhum valor para transferência, tente novamente.");
                    } else {
                        break;
                    }
                }
                System.out.println("Para quem será enviada essa transferência:");
                nome.nextLine();
                String recebidor = nome.nextLine();
                renda -= transferencia;
                System.out.println("Voçe enviou R$"+transferencia+" para "+recebidor);
                historico.add("Voçe enviou R$"+transferencia+" para "+recebidor);
                System.out.println("Voçe deseja realizar mais operações? Digite sim ou não");
                continuar = nome.nextLine();
                break;
            }

            if (opção ==4) {
                System.out.println("Tenha um bom dia, volte sempre "+usuario+" S2!!!!");
                break;
            }
        }
        }
    }

