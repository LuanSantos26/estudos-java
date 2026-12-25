// AULA: ENCAPSULAMENTO (Semana 3) - Passo 2: GETTERS e SETTERS
// O campo fica trancado (private). Para usar, a classe dá "portas" controladas:
// - getter: LÊ o valor.      Ex.: public int getKm() { return km; }
// - setter: MUDA o valor, mas pode CONFERIR antes.
//   Ex.: public void setKm(int novaKm) {
//            if (novaKm >= 0) { km = novaKm; }
//            else { System.out.println("Km inválida!"); }
//        }
// Antes, lembre do exercício pendente no Frota.java (tirar as // de c1.km = -500 e ver o erro).

class CaminhaoGaragem {
    private String placa;
    private int km;

    CaminhaoGaragem(String placa, int km) {
        this.placa = placa;
        this.km = km;
    }

    // EXERCÍCIO 1: crie o getter getPlaca() que devolve a placa.

    // EXERCÍCIO 2: crie o getter getKm() que devolve a km.

    // EXERCÍCIO 3: crie o setter setKm(int novaKm):
    //   - se novaKm for maior ou igual a km atual, troca;
    //   - senão, mostra "Hodômetro não pode voltar!".
}

public class Garagem {
    public static void main(String[] args) {
        CaminhaoGaragem c1 = new CaminhaoGaragem("ABC1D23", 152000);

        // EXERCÍCIO 4: tire as // das linhas abaixo depois de criar os métodos e rode.
        // System.out.println(c1.getPlaca() + " - " + c1.getKm());
        // c1.setKm(153000);   // deve aceitar
        // c1.setKm(100);      // deve mostrar o aviso
        // System.out.println("Km final: " + c1.getKm());  // esperado: 153000
    }
}
