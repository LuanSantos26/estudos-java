// Aula: Arrays (semana 2)
public class Arrays {
    public static void main(String[] args) {
        // EXEMPLO: um array com as placas do pátio
        String[] placas = {"ABC1D23", "XYZ9K87", "QWE4R56"};

        System.out.println("Primeira placa: " + placas[0]);
        System.out.println("Quantidade de placas: " + placas.length);

        for (int i = 0; i < placas.length; i++) {
            System.out.println("Vaga " + i + ": " + placas[i]);
        }

        // EXERCÍCIO (escreva abaixo):
        // 1. Crie um array de int chamado kms com 4 quilometragens.
        // 2. Mostre a segunda quilometragem.
        // 3. Use um for para mostrar todas.
        // 4. Desafio: some todas e mostre o total.
        int total= 0;
        int[] km = {500, 1000, 1500, 2000};
        System.out.println("Segunda quilometragem: " + km[1]);
        for (int i = 0; i < km.length; i++) {
            System.out.println(km[i]);
            total += km[i];
        }
        System.out.println("Total : "+total);
    }
}
