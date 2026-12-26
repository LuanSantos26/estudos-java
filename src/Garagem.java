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
// MODELO DE GETTER:
//
//     public int getKm() {   <- public: dá para usar de fora | int: tipo do que devolve
//         return km;         <- entrega o valor do campo
//     }
//     O nome é "get" + nome do campo.
//
// MODELO DE SETTER:
//
//     public void setKm(int novaKm) {   <- void: não devolve nada | novaKm: o valor que chegou
//         km = novaKm;                  <- guarda o valor novo no campo
//     }
//     O nome é "set" + nome do campo.
// ----------------------------------------------------------------------

class CaminhaoGaragem {
    private String placa;   // trancado
    private int km;         // trancado

    CaminhaoGaragem(String placa, int km) {
        this.placa = placa;
        this.km = km;
    }

    // EXERCÍCIO RESOLVIDO 1 - getter da placa
    // Responde "qual é a placa?". O tipo é String porque a placa é texto.
    // O método se chama getPlaca, mas o return entrega o CAMPO: placa.
    public String getPlaca() {
        return placa;
    }
    // EXERCÍCIO RESOLVIDO 2 - getter da km
    // Responde "qual é a km?". O tipo é int porque a km é número inteiro.

    public int getKm() {
        return km;
    }

    // EXERCÍCIO RESOLVIDO 3 - setter da km COM CONFERÊNCIA
    // É o funcionário do painel: confere antes de anotar.
    //   - SE novaKm for maior ou igual à km atual  -> anota: km = novaKm;
    //   - SENÃO                                    -> só avisa, e a km continua a mesma
    // void: ele só FAZ a troca, não devolve nada. Por isso não tem return.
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

        // EXERCÍCIO RESOLVIDO 4 - testar
        // Aqui fora só dá para usar as "portas": getPlaca, getKm e setKm.
        System.out.println(c1.getPlaca() + " - " + c1.getKm());
        c1.setKm(153000);   // km maior: ACEITA e anota
        c1.setKm(100);      // km menor: RECUSA e mostra o aviso
        System.out.println("Km final: " + c1.getKm());

        // RESULTADO NA TELA:
        // ABC1D23 - 152000
        // Hodômetro não pode voltar
        // Km final: 153000
    }
}
