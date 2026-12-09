import java.util.Scanner;

public class Servicos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Oficina do Luan ===");
        System.out.println("1 - Troca de óleo");
        System.out.println("2 - Alinhamento e balanceamento");
        System.out.println("3 - Revisão elétrica");
        System.out.println("4 - Troca de lonas/pastilhas de freio");
        System.out.print("Escolha: ");

        String servico = " ";
        double preco = 0;
        int opcao = sc.nextInt();

            switch (opcao) {
                case 1 -> {
                    servico = "Troca de óleo";
                    preco = 250.0;
                }
                case 2 -> {
                    servico = "Alinhamento e balanceamento";
                    preco = 350.0;
                }
                case 3 -> {
                    servico = "Revisão Eletrica";
                    preco = 1000.0;
                }
                case 4 -> {
                    servico = "Troca de Lónas/Pastilhas de freio";
                    preco = 800.0;
                }
                default -> {
                    System.out.println("Opção Inválida");
                }
            }
        if (preco > 0) {
            System.out.println("Serviço: " + servico + " | Valor: R$ " + preco);
        }

        sc.close();
    }
}