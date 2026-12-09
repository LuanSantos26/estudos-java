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
        sc.close();
    }
}
