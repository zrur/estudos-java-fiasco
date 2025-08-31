//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Carro implements Veiculo{

    @Override
    public void Frear() {
        System.out.println("CARRO FREADO");
    }

    @Override
    public void Acelerar() {
        System.out.println("Carro ACELERADO");
    }
}