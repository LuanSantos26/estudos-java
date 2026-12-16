public class Metodos {

    // PASSO 1: escreva o método AQUI (acima do main)
    static int calcularKmRodados(int kmAtual, int kmTroca){
        return kmAtual - kmTroca;
    }


    public static void main(String[] args) {

        // PASSO 2: chame o método AQUI e mostre o resultado
        int rodados = calcularKmRodados(152000, 140500);
        System.out.println("Rodou " + rodados + " km " );

    }
}
