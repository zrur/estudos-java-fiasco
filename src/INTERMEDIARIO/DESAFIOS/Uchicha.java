package INTERMEDIARIO.DESAFIOS;

public class Uchicha extends Ninja{
    String habilidadeEspecial;

    public void mostrarHabilidadeEspecial(){
        System.out.println("A sua habilidade especial é " + habilidadeEspecial);
    }

    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        System.out.println("A sua habilidade especial é " + habilidadeEspecial);
    }
}
