import java.util.Scanner;

public class Revisao {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print(" Km atual: ");
        int km  = sc.nextInt();

        System.out.print(" Km da ultima troca: ");
        int kmUltimaTroca = sc.nextInt();

        System.out.print(" Litros gastos: ");
        double litros = sc.nextDouble();

        int kmRodados = km - kmUltimaTroca;

        boolean passouDe10mil = kmRodados > 10000;

        double consumo = kmRodados / litros;

        System.out.println("Rodou "+kmRodados+ " km desde a troca.");
        System.out.println("Passou de 10 mil km ? "+passouDe10mil);
        System.out.println("Consumo: "+consumo+ " km/l");

        if (kmRodados > 10000) {
            System.out.println(" Troca de óleo atrasada !");
        }else if (kmRodados > 8000){
            System.out.println(" Troca de óleo chegando, agende a revisão !");
        }else {
            System.out.println(" Óleo em dia ");
        }
        if (consumo < 2.5){
            System.out.println("Consumo alto, verificar sistema de injeção e peneus ");
        }else {
            System.out.println("Consumo normal");
        }
        sc.close();
    }
}
