// AULA: ENCAPSULAMENTO (Semana 3) - Passo 1
// private = só a própria classe enxerga o campo. É o painel trancado do caminhão.

class CaminhaoFrota {
    String marca;
    String placa;
    private int km; // trancado: fora desta classe, ninguém mexe direto

    CaminhaoFrota(String marca, String placa, int km) {
        this.marca = marca;
        this.placa = placa;
        this.km = km;
    }
}

public class Frota {
    public static void main(String[] args) {
        CaminhaoFrota c1 = new CaminhaoFrota("Scania", "ABC1D23", 152000);
        System.out.println(c1.marca + " - " + c1.placa);

        // TESTE: tire as duas barras da linha abaixo e rode. Vai dar ERRO, e é isso que queremos ver.
        // c1.km = -500;
    }
}
