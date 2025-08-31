    package INTERMEDIARIO.DESAFIOS;

    public class Ninja  {
        String nome;
        String missao;
        int idade;
        String nivelDificuldade;
        String statusMissao;

        public void mostrarInformacoes(){
            System.out.println(
                    "O meu nome é "+ nome
                    + "" +
                    "e a minha idade é " + idade +
                    "e estou na missao de "+ missao +
                    "O nivel da dificuldade é " + nivelDificuldade +
                    "o status da missão está " + statusMissao  );

        }
    }
