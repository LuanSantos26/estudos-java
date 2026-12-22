// AULA: CONSTRUTOR (Semana 3)
// Construtor = o "jeito de fabricar" o objeto já com a ficha preenchida.
// - Tem o MESMO nome da classe e NÃO tem tipo de retorno (nem void).
// - É chamado automaticamente no "new".
// - "this.marca" = o campo do objeto; "marca" sozinho = o valor que chegou.

public class Veiculo {
    String marca;
    String placa;
    int km;

    // Construtor: recebe os 3 dados e guarda no objeto
    Veiculo(String marca, String placa, int km) {
        this.marca = marca;
        this.placa = placa;
        this.km = km;
    }

    public static void main(String[] args) {
        Veiculo v1 = new Veiculo("Scania", "ABC1D23", 152000);
        System.out.println(v1.marca + " - " + v1.placa + " - " + v1.km);
        Veiculo v2 = new Veiculo("Volvo","ABC1F23",100000);
        System.out.println(v2.marca + " - " + v2.placa + " - "+ v2.km);

        // EXERCÍCIO:
        // 1. Crie o v2: um Volvo, placa "ABC1F23", 100000 km, numa linha só.
        // 2. Mostre o v2 na tela igual ao v1.
    }
}
