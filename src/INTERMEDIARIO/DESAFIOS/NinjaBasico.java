package INTERMEDIARIO.DESAFIOS;

public class NinjaBasico implements NiNja {

    String Nome;
    int Idade;
    String Habilidade;

    @Override
    public void executarHablidade() {
        System.out.println("A habilidade "+ Habilidade + " está sendo executada ");
    }

    @Override
    public void mostrarInformações() {
        System.out.println("As informações do ninja são " + " O NOME DELE É " + Nome + " A IDADE É" + Idade + " A habilidade  " + Habilidade);
    }
}
