// ======================================================================
// AULA: CONSTRUTOR e THIS (Semana 3)
// ======================================================================
// CONSTRUTOR = o jeito de fabricar o objeto já com a ficha preenchida.
//
//   - Tem o MESMO nome da classe e NÃO tem tipo de retorno (nem void).
//   - É chamado automaticamente quando você usa o new.
//
// PRA QUE SERVE: no Caminhao.java, cada caminhão precisou de 4 linhas.
// Com construtor, é uma linha só, e ninguém esquece de preencher um campo.
//
//     this.marca = marca;
//     |            +-- o valor que CHEGOU no parâmetro
//     +--------------- o campo DESTE objeto
// ----------------------------------------------------------------------

public class Veiculo {
    String marca;
    String placa;
    int km;

    // Construtor: recebe os 3 dados e guarda no objeto
    Veiculo(String marca, String placa, int km) {
        this.marca = marca;  // campo do objeto = valor que chegou
        this.placa = placa;
        this.km = km;
    }

    public static void main(String[] args) {
        Veiculo v1 = new Veiculo("Scania", "ABC1D23", 152000);  // new chama o construtor
        System.out.println(v1.marca + " - " + v1.placa + " - " + v1.km);
        Veiculo v2 = new Veiculo("Volvo","ABC1F23",100000);
        System.out.println(v2.marca + " - " + v2.placa + " - "+ v2.km);

        // EXERCÍCIO RESOLVIDO: o v2 foi criado numa linha só, já preenchido.
        // Os valores vão na ordem do construtor: marca, placa, km.
        // Trocar a ordem dá erro ou guarda o dado no campo errado.
    }
}
