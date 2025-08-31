package INTERMEDIARIO.DESAFIOS;

public class Main {
    public static void main(String[] args) {
        // Criando um Uchiha para testar
        Ninja sasuke = new Ninja();
        sasuke.nome = "Sasuke Uchiha";
        sasuke.idade = 17;
        sasuke.missao = "Vingança";
        sasuke.nivelDificuldade = "S";
        sasuke.statusMissao = "Em andamento";
        sasuke.nivelDificuldade = "Sharingan";

        // Testando os métodos
        sasuke.mostrarInformacoes(); // Método sobrescrito
        System.out.println();
        sasuke.mostrarHabilidadeEspecial(); // Método específico
    }
}