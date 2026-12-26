// ======================================================================
// AULA: CLASSE e OBJETO (Semana 3)
// ======================================================================
// CLASSE = a ficha de cadastro EM BRANCO (o molde).
// OBJETO = uma ficha PREENCHIDA (um caminhão de verdade).
//
//     Caminhao c1 = new Caminhao();   <- new: cria uma ficha nova
//     c1.marca = "Scania";            <- preenche o campo marca da ficha c1
//
//   marca, placa, km  -> os CAMPOS (atributos) da ficha
//   c1 e c2           -> duas fichas separadas: mudar uma não muda a outra
//   o ponto (c1.km)   -> "a km DO c1"
//
// Neste arquivo há duas classes: Caminhao é o molde, e Patio tem o main e usa o molde.
// Para rodar, use o ▶ da classe Patio.
// ----------------------------------------------------------------------

public class Caminhao {
    String marca;  // campo: todo caminhão tem uma marca
    String placa;  // campo: e uma placa
    int km;  // campo: e uma km
}
 class Patio{
    public static void main(String[] args) {
        Caminhao c1 = new Caminhao();  // cria a primeira ficha, ainda em branco
        c1.marca ="Scania";  // preenche os campos da ficha c1
        c1.placa = "ABC1D23";
        c1.km = 152000;

        Caminhao c2 = new Caminhao();  // cria outra ficha, separada da c1
        c2.marca ="Volvo";
        c2.placa = "ABC1F23";
        c2.km = 100000;

        System.out.println(c1.marca + " - " + c1.placa + " - " + c1.km);  // lê os campos da ficha c1
        System.out.println(c2.marca + " - " + c2.placa + " - " + c2.km);
    }
}
