import java.util.Scanner;

public class Idade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Pergunta o nome
        System.out.print("Qual é o seu nome? ");
        String nome = sc.nextLine();        // qual método lê um TEXTO?

        // 2. Pergunta o ano
        System.out.print("Em que ano você nasceu? ");
        int ano = sc.nextInt();           // qual método lê um NÚMERO INTEIRO?

        // 3. Calcula a idade
        int idade =  2026 - ano;         // ano atual menos o ano que a pessoa digitou

        // 4. Mostra o resultado
        System.out.println("Olá, " + nome + "! Você tem " + idade + " anos.");
        sc.close();
    }

}