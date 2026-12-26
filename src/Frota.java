// ======================================================================
// AULA: ENCAPSULAMENTO com PRIVATE (Semana 3) - Passo 1
// ======================================================================
// PROBLEMA: sem proteção, qualquer parte do programa mexe direto no campo:
//     c1.km = -500;   <- o Java aceita, e o caminhão fica com km NEGATIVA!
// É como deixar o painel aberto pra qualquer um voltar o hodômetro.
//
// SOLUÇÃO: trancar o campo com a palavra PRIVATE.
//     private int km;
//     |       |   |
//     |       |   +-- nome do campo
//     |       +------ tipo (número inteiro)
//     +-------------- private: SÓ a própria classe enxerga esse campo
//
// SEM private -> qualquer classe lê e muda.        (painel aberto)
// COM private -> só a classe dona lê e muda.       (painel trancado)
// Fora da classe, tentar usar o campo dá ERRO e o programa nem roda.
// ----------------------------------------------------------------------

 class CaminhaoFrota {
    String marca;      // aberto: qualquer um mexe////
      String placa;      // aberto: qualquer um mexe
    private int km;    // TRANCADO: só a classe CaminhaoFrota mexe

    // Construtor: monta o caminhão já com os dados (aula do Veiculo)
    CaminhaoFrota(String marca, String placa, int km) {
        this.marca = marca;
        this.placa = placa;
        this.km = km;   // aqui PODE, porque estamos DENTRO da classe dona
    }
}

public class Frota {      // outra classe: está FORA da CaminhaoFrota
    public static void main(String[] args) {
        CaminhaoFrota c1 = new CaminhaoFrota("Scania", "ABC1D23", 152000);
        System.out.println(c1.marca + " - " + c1.placa);   // marca e placa estão abertas: funciona

        // EXERCÍCIO 1 - ver o erro do private
        // Tire as // da linha abaixo e rode (▶).
         //c1.km = -500;
        // O que deve acontecer: ERRO, com a mensagem "km has private access in CaminhaoFrota"
         //(o km é privado dentro da CaminhaoFrota). Depois coloque as // de volta.

        // EXERCÍCIO 2 - trancar a placa
        // Lá em cima, coloque private na frente de "String placa;".
        // Rode de novo. Vai dar erro em c1.placa no println acima.
        // Pergunta pra me responder: por que deu erro? (Dica: releia a tabela SEM/COM private.)
        // Para continuar, volte a placa sem private. Depois, no Garagem.java,
        // você aprende a ler um campo private do jeito certo: com getter.

        // RESULTADO ESPERADO (com as // no lugar):
        // Scania - ABC1D23
    }
}
