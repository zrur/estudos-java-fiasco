package INICIANTE;

public class arary {
    public static void main(String[] args) {
        //array 2d um array que vai levar um array atras dele //maatriz
        //array de referencias
        String[][] ninjasEAldeias = new String[3][3];

        ninjasEAldeias[0][0] = "Konaha";//linha numero 0 e coluna 0
        ninjasEAldeias[0][1] = "Naruto Uzumaki";
        ninjasEAldeias[0][2] = "Sasuke Uchicha";


        ninjasEAldeias[1][0] = "Nevoa";
        ninjasEAldeias[1][1] = "Zabuza";
        ninjasEAldeias[1][2] = "Haku";

        ninjasEAldeias[1][0] = "Deserto";
        ninjasEAldeias[1][1] = "Gaara";
        ninjasEAldeias[1][2] = "Temari";

        for (int i = 0; i <ninjasEAldeias.length ; i++) {
            System.out.println(ninjasEAldeias[i][0]);
        }
    }
}
