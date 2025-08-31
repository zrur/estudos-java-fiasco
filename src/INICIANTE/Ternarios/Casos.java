package INICIANTE.Ternarios;

public class Casos {
    public static void main(String[] args) {

        /*INICIANTE.arrays.Ternarios sao maneiras de reduzir o codigo
        * variavel = (condição) ? valorSeVerdadeiro : valorSeFalso
        *
        * */

        short numeroDeMissoes = 11;
        String nivel = (numeroDeMissoes >= 10) ? "Esse ninja esta com mais de 10 missoes " : "Esse ninja tem menos de 10 missoes ";
        //condição : valor_se_verdadeiro ? valor_se_falso
        int resultado = (5 > 3) ? 10 : 20;
        System.out.println(resultado);
    }
}
