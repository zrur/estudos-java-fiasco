package INICIANTE;

public class agrupa {
    public static void main(String[] args) {

        // 0 1 2 nao 1 2 3
        //Array sao tipos referencias
        //unica memoria
        //array quando nao inicializa valor nenhum inicia como null
        String[] ninja = new String[4];
        ninja[0] = "Naruto";
        ninja[1] = "Sasuke";
        ninja[2] = "Sakura";
        ninja[3] = "Hinata";
        System.out.println(ninja[0]);

        //redaclarar
        String  nomeNinja = "Naruto Uzumaki";
        nomeNinja = "Boruto Uzumaki";
        System.out.println(nomeNinja);
        ninja = new String[7];
        ninja[0] = "Naruto bololo";
        ninja[1] = "Sasuke tobirama";
        ninja[2] = "Sakura sarutobi";
        ninja[3] = "Hinata namikaze";
        ninja[4] = "Tsunade";
        ninja[5] = "Minato";
        ninja[6] = "João Seniu";
        System.out.println(ninja[0]);


        for (int i = 0; i < 7; i++) {
            System.out.println(ninja[i]);
        }


        //Garbage Collecttor
        //redeclarando qualquer coisa seja um array, a gente ta sobrescrevendo a memoria ali
        //redeclarar array
        ninja = new String[6];
        System.out.println(ninja[0]);
        //Array idade
        //array quando nao inicializa valor nenhum inicia como 0
        int[]idade = new int[2];
        System.out.println(idade[0]);

        //Varias memorias
       // String nomeDoNinja1 = "Gaara do deserto";
       // String nomeDoNinja2 = "Rock Lee";

        //array do tipo boolean vai devolver tipo false
        boolean[] verdadeiroOuFalso = new boolean[1];
        System.out.println(verdadeiroOuFalso[0]);

        //double inicializa como 0.0
        double[] flutuante = new double[0];
        System.out.println(flutuante[0]);

    }
    /*array sempre vai ter um tipo defnido
    * listas tem tamanhos feclicivos
    * */
    /* tres ninjas = ter slots*/
}
