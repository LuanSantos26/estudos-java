// ======================================================================
// AULA: GETTERS e SETTERS (Semana 3)
// ======================================================================
// IDEIA: o campo private é um painel TRANCADO. Ninguém de fora mexe nele.
// Para usar, a classe oferece 2 tipos de "porta":
//
//   GETTER = porta para LER.   Só mostra o valor, não muda nada.
//   SETTER = porta para MUDAR. Antes de trocar, pode CONFERIR se o valor é válido.
//
// Pense no hodômetro: qualquer um pode LER a km (getter),
// mas só o mecânico autorizado TROCA, e nunca para menos (setter com if).
//
// ----------------------------------------------------------------------
// MODELO DE GETTER (copie o formato):
//
//     public int getKm() {      <- public: pode usar fora da classe
//         return km;            <- int: tipo do valor que devolve
//     }                         <- getKm: "get" + nome do campo
//                               <- return: devolve o valor
//
// MODELO DE SETTER (copie o formato):
//
//     public void setKm(int novaKm) {   <- void: não devolve nada
//         km = novaKm;                  <- novaKm: o valor que chegou
//     }                                 <- guarda no campo
// ----------------------------------------------------------------------

class CaminhaoGaragem {
    private String placa;   // trancado
    private int km;         // trancado

    CaminhaoGaragem(String placa, int km) {
        this.placa = placa;
        this.km = km;
    }

    // EXERCÍCIO 1 - getter da placa
    // Crie um método que DEVOLVE a placa.
    // Dica: igual ao modelo getKm, mas o tipo é String e o nome é getPlaca.
    public String getPlaca() {
        return placa;
    }
    // EXERCÍCIO 2 - getter da km
    // Crie o método getKm() que DEVOLVE a km. (É o próprio modelo acima.)

    public int getKm() {
        return km;
    }

    // EXERCÍCIO 3 - setter da km COM CONFERÊNCIA
    // Crie setKm(int novaKm). Ele deve:
    //   - SE novaKm for maior ou igual à km atual  -> trocar: km = novaKm;
    //   - SENÃO                                    -> mostrar "Hodômetro não pode voltar!"
    // Dica: use if / else, igual na aula de troca de óleo.
    public void setKm(int novaKm) {
        if (novaKm >= km) {
            km=novaKm;
        }else {
            System.out.println("Hodômetro não pode voltar");
        }
    }
}

public class Garagem {
    public static void main(String[] args) {
        CaminhaoGaragem c1 = new CaminhaoGaragem("ABC1D23", 152000);

        // EXERCÍCIO 4 - testar
        // Depois de fazer os exercícios 1, 2 e 3, tire as // das 4 linhas abaixo e rode (▶).
        System.out.println(c1.getPlaca() + " - " + c1.getKm());
        c1.setKm(153000);   // km maior: deve ACEITAR
        c1.setKm(100);      // km menor: deve mostrar o AVISO
        System.out.println("Km final: " + c1.getKm());

        // RESULTADO ESPERADO NA TELA:
        // ABC1D23 - 152000
        // Hodômetro não pode voltar!
        // Km final: 153000
    }
}
