package INICIANTE.Scanner;
import java.util.Scanner;

public class ScannerDoUsuario {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        String nomeDoNinja = entrada.nextLine();

        System.out.println("NOME DO NINJA é " + nomeDoNinja);


        System.out.println("escreva aqui a idade do seu ninja");
        int idadeNinja = entrada.nextInt();
        System.out.println("a idade escrita foi" +idadeNinja );
        
        entrada.close();


    }
}
