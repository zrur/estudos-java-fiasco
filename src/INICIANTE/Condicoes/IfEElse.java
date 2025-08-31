package INICIANTE.Condicoes;

public class IfEElse {
    public static void main(String[] args) {

        // Ninja Naruto
        String nome = "Naruto Uzumaki";
        int idade = 16;
        boolean hokage = false;
        short numeroDeMissoes = 14;
        //se (condicao) {faca isso}
        if (numeroDeMissoes == 10 && idade > 15) {
            System.out.println("Rank: Chunnin");
        } else if (numeroDeMissoes >= 20) {
            System.out.println("Rank: Jounin");
        } else if (numeroDeMissoes <= 9) {
            System.out.println("Rank: Gennim");

        } else {
            System.out.println("n tem volta");
        }
    }

}

