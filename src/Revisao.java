// ======================================================================
// AULA: IF / ELSE, tomar decisões (Semana 1)
// ======================================================================
// PRA QUE SERVE: fazer uma coisa OU outra, dependendo de uma condição.
//
//     if (kmRodados > 10000) {          <- SE for verdade, faz isto
//     } else if (kmRodados > 8000) {    <- SENÃO, SE esta for verdade, faz isto
//     } else {                          <- SENÃO (nenhuma deu certo), faz isto
//     }
//
// O Java testa de cima para baixo e PARA na primeira que for verdade.
// Por isso o maior número (10000) vem antes do menor (8000).
//
// Aqui o programa calcula os km desde a troca de óleo e o consumo,
// e usa o if para dizer se está na hora da revisão.
// ----------------------------------------------------------------------

import java.util.Scanner;

public class Revisao {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print(" Km atual: ");
        int km  = sc.nextInt();  // km que está no painel agora

        System.out.print(" Km da ultima troca: ");
        int kmUltimaTroca = sc.nextInt();  // km anotada na última troca de óleo

        System.out.print(" Litros gastos: ");
        double litros = sc.nextDouble();  // double, porque litros podem ter decimal

        int kmRodados = km - kmUltimaTroca;  // quanto rodou desde a troca

        boolean passouDe10mil = kmRodados > 10000;  // guarda a resposta: true ou false

        double consumo = kmRodados / litros;  // int / double dá double: não perde o decimal

        System.out.println("Rodou "+kmRodados+ " km desde a troca.");
        System.out.println("Passou de 10 mil km ? "+passouDe10mil);
        System.out.println("Consumo: "+consumo+ " km/l");

        if (kmRodados > 10000) {  // testa primeiro o caso mais grave
            System.out.println(" Troca de óleo atrasada !");
        }else if (kmRodados > 8000){  // só chega aqui se NÃO passou de 10000
            System.out.println(" Troca de óleo chegando, agende a revisão !");
        }else {
            System.out.println(" Óleo em dia ");
        }
        if (consumo < 2.5){  // outro if, separado: olha só o consumo
            System.out.println("Consumo alto, verificar sistema de injeção e pneus ");
        }else {
            System.out.println("Consumo normal");
        }
        sc.close();
    }
}
