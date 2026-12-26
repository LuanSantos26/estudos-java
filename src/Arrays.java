// ======================================================================
// AULA: ARRAYS, vários valores numa variável só (Semana 2)
// ======================================================================
// PENSE NO PÁTIO: um array é uma fila de vagas numeradas, e a primeira é a vaga 0.
//
//     String[] placas = {"ABC1D23", "XYZ9K87", "QWE4R56"};
//        vaga:               0          1          2
//
//   placas[0]      -> o que está na vaga 0 (a PRIMEIRA)
//   placas.length  -> quantas vagas existem (3)
//
// ARRAY + FOR: o i passa por todas as vagas: 0, 1, 2.
//     for (int i = 0; i < placas.length; i++)
//     Usa < e não <=, porque com 3 vagas a última é a 2. A vaga 3 não existe e daria erro.
//
// SOMAR TUDO: comece com total = 0 e, a cada volta, total += km[i]
// (é o mesmo que total = total + km[i]).
// ----------------------------------------------------------------------

public class Arrays {
    public static void main(String[] args) {
        // EXEMPLO: um array com as placas do pátio
        String[] placas = {"ABC1D23", "XYZ9K87", "QWE4R56"};

        System.out.println("Primeira placa: " + placas[0]);  // vaga 0 = a primeira
        System.out.println("Quantidade de placas: " + placas.length);  // quantas placas existem

        for (int i = 0; i < placas.length; i++) {
            System.out.println("Vaga " + i + ": " + placas[i]);
        }

        // EXERCÍCIO RESOLVIDO: array de km, com soma
        int total= 0;  // o total começa zerado
        int[] km = {500, 1000, 1500, 2000};  // 4 números: vagas 0, 1, 2 e 3
        System.out.println("Segunda quilometragem: " + km[1]);  // a segunda é a vaga 1, porque a contagem começa no 0
        for (int i = 0; i < km.length; i++) {
            System.out.println(km[i]);
            total += km[i];  // soma a km desta vaga no total
        }
        System.out.println("Total : "+total);
    }
}
