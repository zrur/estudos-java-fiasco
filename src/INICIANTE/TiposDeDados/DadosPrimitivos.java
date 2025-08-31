package INICIANTE.TiposDeDados;

public class DadosPrimitivos {
    public static void main(String[] args) {
        /*
        *int: Números inteiros.
        float: Números de ponto flutuante de precisão simples.
        double: Números de ponto flutuante de precisão dupla.
        char: Um único caractere.
        boolean: Valores verdadeiros ou falsos.
        byte: Números inteiros pequenos.
        short: Números inteiros menores que um int.
        Long: Números inteiros maiores que um int.
        *
        * Criar um Ninja
        * */
        String NinjaFoda;
        int idade = 16;
        double altura = 1.90;
        char inicial = 'N';
        boolean vivoOuMorto = true;
        Long saldoBancario = 999999L; //guarda numeros muitos grandes

        /**/

        /*
         * Dados nao primitivos: String, Array, Class, enum
         * Objetivo: Criar um ninja, e atribuir metodos a ele.
         * */

        // Declarando a variavel como NARUTO UZUMAKI
        String nome = "Naruto Uzumaki";
        String nomeEmCaixaAlta = nome.toUpperCase(); // ToUppercase vai colocar tudo em CAPSLOCK
        System.out.println("Esse texto esta em CAPSLOCK: " + nomeEmCaixaAlta);
        System.out.println("Esse texto esta normal: " + nome);

        String aldeia = "ALDEIA DA FOLHA";
        String aldeiaEmCaixaBaixa = aldeia.toLowerCase(); // TolowerCase vai colocar tudo em caixa baixa/minusculo
        System.out.println(aldeiaEmCaixaBaixa);
    }
}
