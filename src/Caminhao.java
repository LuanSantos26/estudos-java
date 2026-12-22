public class Caminhao {
    String marca;
    String placa;
    int km;
}
 class Patio{
    public static void main(String[] args) {
        Caminhao c1 = new Caminhao();
        c1.marca ="Scania";
        c1.placa = "ABC1D23";
        c1.km = 152000;

        Caminhao c2 = new Caminhao();
        c2.marca ="Volvo";
        c2.placa = "ABC1F23";
        c2.km = 100000;

        System.out.println(c1.marca + " - " + c1.placa + " - " + c1.km);
        System.out.println(c2.marca + " - " + c2.placa + " - " + c2.km);
    }
}
