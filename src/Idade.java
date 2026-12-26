// ======================================================================
// AULA: SCANNER, ler o que a pessoa digita (Semana 1)
// ======================================================================
// PRA QUE SERVE: sem ele, o valor fica fixo no código. Com ele, o programa pergunta.
//
//   import java.util.Scanner;              -> traz o Scanner para este arquivo
//   Scanner sc = new Scanner(System.in);   -> cria o leitor do teclado
//   sc.nextLine()    -> lê um TEXTO
//   sc.nextInt()     -> lê um número INTEIRO
//   sc.nextDouble()  -> lê um número com DECIMAL
//   sc.close()       -> fecha o leitor no final
//
// print   -> mostra e continua na mesma linha (bom para perguntas).
// println -> mostra e pula linha.
// ----------------------------------------------------------------------

import java.util.Scanner;

public class Idade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Pergunta o nome
        System.out.print("Qual é o seu nome? ");
        String nome = sc.nextLine();        // nextLine lê um TEXTO

        // 2. Pergunta o ano
        System.out.print("Em que ano você nasceu? ");
        int ano = sc.nextInt();           // nextInt lê um NÚMERO INTEIRO

        // 3. Calcula a idade
        int idade =  2026 - ano;         // ano atual menos o ano que a pessoa digitou

        // 4. Mostra o resultado
        System.out.println("Olá, " + nome + "! Você tem " + idade + " anos.");
        sc.close();  // terminou de ler: fecha o leitor
    }

}
