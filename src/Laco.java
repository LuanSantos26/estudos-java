// ======================================================================
// AULA: LAÇOS FOR e WHILE, repetir (Semana 2)
// ======================================================================
// PRA QUE SERVE: repetir um trecho sem escrever a mesma linha várias vezes.
//
// FOR = quando você SABE quantas vezes vai repetir.
//     for (int i = 1; i <= 3; i++)
//          |          |       +-- i++: soma 1 no fim de cada volta
//          |          +---------- continua ENQUANTO isto for verdade
//          +--------------------- começa em 1
//
// WHILE = repete ENQUANTO a condição for verdade.
//     while (combustivel > 0) { ... combustivel--; }
//     combustivel-- tira 1 a cada volta. Sem isso, o laço nunca acabaria!
// ----------------------------------------------------------------------

public class Laco {
    public static void main(String[] args) {
        for (int i =1; i <= 3; i++) {  // i vale 1, depois 2, depois 3
            System.out.println("Revisão do caminhão "+i);
        }
        int combustivel = 5;  // ponto de partida da contagem
        while (combustivel > 0) {  // repete enquanto tiver combustível
            System.out.println( combustivel);
            combustivel--;  // tira 1: 5, 4, 3, 2, 1
        }
        System.out.println("Motor Ligado! ");  // só roda depois que o laço acaba
    }
}
