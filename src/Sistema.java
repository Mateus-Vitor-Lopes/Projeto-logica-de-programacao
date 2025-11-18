import java.util.Scanner;

public class Sistema {
    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);
        int i = 0;
        String nome = "Mateus";
        String tipoConta = "Corrente";
        int saldo = 2500;

        do {

            System.out.println("""
                    \nPara prosseguir com o seu atendimento oque deseja fazer?
                    
                    1 - Ver Dados
                    2 - Receber dinheiro
                    3 - Transferir dinheiro
                    4 - Sair
                    """);

                    i = leitor.nextInt();

                    if (i == 1) {
                        System.out.printf("""
                    =============================================
                    Seu nome é: %s
                    Seu tipo de conta é: %s
                    Seu saldo atual é de R$%d
                    =============================================
                    """, nome, tipoConta, saldo);
                    }

                    if (i == 2) {
                        System.out.println("""
                                Valor que deseja receber?
                                Digite abaixo:
                                """);
                        saldo += leitor.nextInt();
                        System.out.println("O saldo agora é de R$" + saldo);
                    }

                    if (i == 3) {
                        System.out.println("""
                                Valor que desaja transferir?
                                Digite abaixo:
                                """);
                            int x = leitor.nextInt();

                            if (x <= saldo) {
                                saldo -= x;
                                System.out.println("O saldo agora é de R$" + saldo);
                            } else {
                                System.out.println("Você não possuí saldo o suficiente!");
                            }

                    }

                    if (i > 4) {
                        System.out.println("Erro no valor digitado tente novamente!");
                    }

        } while (i != 4);

    }

}
