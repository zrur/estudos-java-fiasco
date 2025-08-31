package INTERMEDIARIO;

public class Hokages {

    String nome;
    int idade;
    boolean vivoOuNao;
    String aldeia;
    int missoes;
    double saldo;

    public Hokages (){
        //construtor vazio sem argumentos
    }
    //crirar um cnstutor com argumento
    public  Hokages (String nome){
        this.nome = nome;
    }
    public Hokages (int idade){
        this.idade = idade;
    }
    //ALL ARGS CONSTRUCORS

    public Hokages(String nome, int idade, boolean vivoOuNao){
        this.nome = nome;
        this.idade = idade;
        this.vivoOuNao = vivoOuNao;

    }



}
