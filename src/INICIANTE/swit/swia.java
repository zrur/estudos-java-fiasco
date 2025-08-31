package INICIANTE.swit;

import java.util.Scanner;

public class swia {
    public static void main(String[] args) {
        Scanner caixaDeTexto = new Scanner(System.in);
        /*
        * Switch cases com casos especificos
        *pedir pro usuario escokher
        *  */
        System.out.println("Escolha um personagem: ");
        System.out.println("1 - Naruto Uzumaki");
        System.out.println("2 - Sasuke Uchicha");
        System.out.println("3 - Sakura Haruno");

        int escolhaDoUsuario = caixaDeTexto.nextInt();

        System.out.println("Voce digitou o numero: " + escolhaDoUsuario);

        switch ( escolhaDoUsuario) {
            case 1:
                System.out.println("O usuario escolheu o Naruto Uzumaki");
                break;
                        case 2:
                        System.out.println("O usuario escolheu o Sasuke Uchicha");
                        break;
                            case 3:
                            System.out.println("O usuario escolheu o Sakura");
                            break;
            default:
                System.out.println("Voce nao digitou uma resposta valida! Tente denovo");


        }
        caixaDeTexto.close();
    }
}
