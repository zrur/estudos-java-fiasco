package INTERMEDIARIO.DESAFIOS;

public class NinjaAvançado extends NinjaBasico implements NiNja {

    public NinjaAvançado(String nome,int idade, String habilidade, String especilidade){
        super(nome,idade,habilidade);
        this.especilidade = new es
    }

    @Override
    public void executarHablidade() {
        System.out.println("A habilidade "+ Habilidade + " está sendo executada ");
    }

    @Override
    public void mostrarInformações() {
        System.out.println("As informações do ninja são " + " O NOME DELE É " + Nome + " A IDADE É" + Idade + " A habilidade  " + Habilidade);
    }
}
