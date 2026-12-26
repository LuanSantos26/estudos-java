// ======================================================================
// AULA: MÉTODOS (Semana 2)
// ======================================================================
// MÉTODO = um serviço com nome. Você escreve uma vez e chama quando precisar.
//
//     static int calcularKmRodados(int kmAtual, int kmTroca) {
//            |   |                 |
//            |   |                 +-- parâmetros: o que ele RECEBE
//            |   +-------------------- nome do serviço
//            +------------------------ tipo do que ele DEVOLVE
//         return kmAtual - kmTroca;    <- return: entrega o resultado
//     }
//
// void    -> só FAZ algo, não devolve nada (ex.: saudar mostra uma mensagem).
// int, double, boolean, String -> DEVOLVE um valor desse tipo, com return.
//
// Quem chama pode guardar o que voltou:
//     int rodados = calcularKmRodados(152000, 140500);
//
// static -> deixa o main chamar o método direto, sem criar um objeto antes.
// ----------------------------------------------------------------------

public class Metodos {

    // EXEMPLO 1: método void (não devolve nada, só FAZ algo)
    static void saudar(String nome) {
        System.out.println("Bem-vindo à oficina, " + nome + "!");
    }

    // EXEMPLO 2: método com retorno (devolve um double)
    static double calcularConsumo(int km, double litros) {
        return km / litros;
    }

    // EXERCÍCIO RESOLVIDO 1: método com retorno (devolve um int)
    static int calcularKmRodados(int kmAtual, int kmTroca) {
        return kmAtual - kmTroca;  // entrega a diferença para quem chamou
    }


    // EXERCÍCIO RESOLVIDO 2: método que responde sim ou não (devolve um boolean)
    static boolean precisaTrocarOleo (int kmRodados) {
        return kmRodados > 10000;  // a própria comparação já é true ou false
    }


    public static void main(String[] args) {
        // Usando o exemplo 1
        saudar("Luan");  // void: só chama, não guarda nada

        // Usando o exemplo 2
        double consumo = calcularConsumo(11500, 4100);
        System.out.println("Consumo: " + consumo + " km/l");

        // Usando o seu método
        int rodados = calcularKmRodados(152000, 140500);  // guarda o que o método devolveu
        System.out.println("Rodou " + rodados + " km");

        // Usa o resultado de um método (rodados) dentro de outro
        boolean trocarOleo = precisaTrocarOleo(rodados);
        System.out.println("Trocar Oleo: " + trocarOleo);
    }
}
