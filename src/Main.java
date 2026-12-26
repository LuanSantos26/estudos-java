// ======================================================================
// AULA: VARIÁVEIS e TIPOS (Semana 1)
// ======================================================================
// VARIÁVEL = uma etiqueta com nome que guarda um valor.
//     int ano = 2010;     <- tipo, nome, valor
//
// TIPO = o que cabe dentro dela:
//   String  -> texto, sempre entre aspas:  "Scania"
//   int     -> número inteiro:             2010
//   double  -> número com decimal:         500_000.0  (o _ só facilita a leitura)
//   boolean -> true (sim) ou false (não)
//
// System.out.println(...) -> mostra na tela e pula para a próxima linha.
// "marca = " + marca      -> o + junta o texto com o valor da variável.
// main                    -> por onde o programa começa a rodar.
// ----------------------------------------------------------------------

public class Main {
    public static void main(String[] args) {
    String marca = "Scania";  // texto: entre aspas
    String placa  = "ABC123";
    int ano= 2010 ;  // número inteiro
    double quilometragrem= 500_000.0;  // número com decimal
    boolean EmManutencao = true ;  // sim ou não (true = está em manutenção)

        System.out.println("marca = "+ marca );  // o + junta o texto com o valor
        System.out.println("placa = "+ placa );
        System.out.println("ano = "+ ano );
        System.out.println("kilometragem = "+ quilometragrem );
        System.out.println("Em manutencao = "+ EmManutencao );
    }
}
