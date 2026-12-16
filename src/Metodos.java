public class Metodos {

    // EXEMPLO 1: método void (não devolve nada, só FAZ algo)
    static void saudar(String nome) {
        System.out.println("Bem-vindo à oficina, " + nome + "!");
    }

    // EXEMPLO 2: método com retorno (devolve um double)
    static double calcularConsumo(int km, double litros) {
        return km / litros;
    }

    // SEU EXERCÍCIO: método com retorno (devolve um int)
    static int calcularKmRodados(int kmAtual, int kmTroca) {
        return kmAtual - kmTroca;
    }


    // PRÓXIMO EXERCÍCIO: crie aqui o método precisaTrocarOleo
    static boolean precisaTrocarOleo (int kmRodados) {
        return kmRodados > 10000;
    }


    public static void main(String[] args) {
        // Usando o exemplo 1
        saudar("Luan");

        // Usando o exemplo 2
        double consumo = calcularConsumo(11500, 4100);
        System.out.println("Consumo: " + consumo + " km/l");

        // Usando o seu método
        int rodados = calcularKmRodados(152000, 140500);
        System.out.println("Rodou " + rodados + " km");

        // PRÓXIMO EXERCÍCIO: chame aqui o precisaTrocarOleo(rodados)
        boolean trocarOleo = precisaTrocarOleo(rodados);
        System.out.println("Trocar Oleo: " + trocarOleo);
    }
}
