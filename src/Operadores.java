// ======================================================================
// AULA: OPERADORES, contas e comparações (Semana 1)
// ======================================================================
// CONTAS:       +  soma    -  subtrai    *  multiplica    /  divide    %  resto
// COMPARAÇÕES:  >  maior   <  menor   >= maior ou igual   == igual   != diferente
//               A resposta de uma comparação é sempre true ou false (boolean).
//
// CUIDADO 1: int dividido por int corta o decimal. 17 / 5 dá 3, e não 3.4.
//            Para não perder o decimal, um dos dois precisa ser double: 17.0 / 5.
// CUIDADO 2: = GUARDA um valor (km = 9500). == COMPARA dois valores (km == 9500).
//
// PRA QUE SERVE O RESTO (%): saber se um número é par (a % 2 == 0).
// ----------------------------------------------------------------------

// Aula 2 - Operadores (anotações de referência)
public class Operadores {
    public static void main(String[] args) {
        // Operadores aritméticos
        int a = 17;
        int b = 5;
        System.out.println("Soma: " + (a + b));            // 22
        System.out.println("Subtração: " + (a - b));       // 12
        System.out.println("Multiplicação: " + (a * b));   // 85
        System.out.println("Divisão int: " + (a / b));     // 3 (int corta o decimal)
        System.out.println("Divisão double: " + (17.0 / b)); // 3.4
        System.out.println("Resto (%): " + (a % b));       // 2
        System.out.println("17 é par? " + (a % 2 == 0));   // false

        // Operadores de comparação (resultado é boolean)
        int km = 9500;
        System.out.println("km > 10000: " + (km > 10000));   // false
        System.out.println("km < 10000: " + (km < 10000));   // true
        System.out.println("km >= 9500: " + (km >= 9500));   // true
        System.out.println("km == 9500: " + (km == 9500));   // true  (== compara, = guarda)
        System.out.println("km != 9500: " + (km != 9500));   // false
    }
}
