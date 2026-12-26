// ======================================================================
// AULA: SWITCH, menu de opções (Semana 1)
// ======================================================================
// PRA QUE SERVE: escolher entre várias opções fixas. Fica mais limpo que muitos if.
//
//     switch (opcao) {             <- olha o valor de opcao
//         case 1 -> { ... }        <- se for 1, faz isto
//         case 2 -> { ... }        <- se for 2, faz isto
//         default -> { ... }       <- se não for nenhum dos casos
//     }
//
// QUANDO USAR: switch para valores exatos (1, 2, 3...); if para faixas (km > 10000).
//
// Opção inválida deixa o preco em 0. Por isso o if (preco > 0) no final
// só mostra o serviço quando a opção existe.
// ----------------------------------------------------------------------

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

        String servico = " ";  // criadas antes do switch para poder usar depois dele
        double preco = 0;  // começa em 0: se continuar 0, a opção não existia
        int opcao = sc.nextInt();  // o número que a pessoa escolheu

            switch (opcao) {  // vai direto para o case com esse número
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
                default -> {  // qualquer número fora de 1 a 4
                    System.out.println("Opção Inválida");
                }
            }
        if (preco > 0) {  // só mostra se escolheu um serviço válido
            System.out.println("Serviço: " + servico + " | Valor: R$ " + preco);
        }

        sc.close();
    }
}
