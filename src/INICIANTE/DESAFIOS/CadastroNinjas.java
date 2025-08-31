package INICIANTE.DESAFIOS;
import java.util.Scanner;
public class CadastroNinjas {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int numeroMaximo = 10;
        String[] nomes = new String[numeroMaximo];


        int ninjasCadastrados = 0;
        int opcoes = 0;
        int opcao = 0;

        while (opcao !=3) {
            System.out.println("Bem-vindo Hokage ao Cadastro de Ninjas");
            System.out.println("\n===== Menu Ninja =====");
            System.out.println("1. Cadastrar Ninja");
            System.out.println("2. Listar Ninjas");
            System.out.println("3. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = entrada.nextInt();
            entrada.nextLine();

            switch (opcao) {
                case 1:
                    if (ninjasCadastrados < numeroMaximo) {
                        System.out.println("Você escolheu o Cadastro dos Ninjas: ");
                        System.out.println("Digite o nome: ");
                        String nomeNinja = entrada.nextLine();
                        nomes[ninjasCadastrados] = nomeNinja;
                        ninjasCadastrados++;
                        System.out.println("Ninja cadastrado com sucesso!");
                    }else {
                        System.out.println("A lista de ninjas esta cheia");
                    }
                    break;

                case 2:
                    if (ninjasCadastrados == 24 ){
                        System.out.println("Nenhum ninja encontrado ");
                        break;
                    }else {
                        System.out.println("OS NINJAS CADASTRADOS SÃO ");

                    }
                    for (int i = 0; i <nomes.length ; i++) {
                        System.out.println(nomes[i]);
                        break;
                        
                    }
                case 3:
                    if (opcao == 3){
                        System.out.println("Saindo do programa !");
                        break;
                    }

                default:
                    if (opcao != 3)
                    System.out.println("Esse opcao nao é valida.");
                    break;
            }
        }
    }
}