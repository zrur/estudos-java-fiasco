package INICIANTE.lacos;

public class Loui {
    public static void main(String[] args) {

        /*
        * Laços de Repetição
        * while = For
        * */

        //While
        // while (condicao) {Tudo aqui vai acontencer}

        int numeroDeClones = 0;
        int numeroMaximoDeClones = 40;

        while(numeroDeClones <= numeroMaximoDeClones){
            numeroDeClones++;
            System.out.println(" O naruto fez um clone das sombras " + numeroDeClones);
        }
        //FOR
        for (int i = 0; i < numeroDeClones ; i++) {
            System.out.println(" O naruto esta se clonando e ja se clonou " + i);
        }
    }
}
