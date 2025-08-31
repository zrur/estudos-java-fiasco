package INTERMEDIARIO;


public class Main {
    public static void main(String[] args) {


        Hokages Hashirama = new Hokages();
        Hashirama.idade = 17;

        Hokages Tobirama = new Hokages("Tobiramo seniu");
        System.out.println(Tobirama.nome);

        Hokages Hiruzen = new Hokages(70);
        System.out.println(Hiruzen.idade);

        Hokages Minato = new Hokages("Minarto Namikase", 132, false);
        System.out.println(Minato.vivoOuNao);
    }


}
        //ALL ARGS CONSTRUCORS
 //criar ninja
//Uchicha Sasuke = new Uchicha();
//Sasuke.nome = "Sasuke Uchicha";
//Sasuke.aldeia = "Aldeia da FOlha";
//Sasuke.idade = 18;
//Sasuke.ShariganAtivado();

//Harumo Sakura = new Harumo();
/////Sakura.nome = "Sakura Haruno";
//Sakura.aldeia = "Aldeia da Folha";
////  Sakura.idade = 19;
//// Sakura.AtivarCura();
////
////    //criar ninja sasuke ochica - sake é um objeto
////   Uzumaki Naruto = new Uzumaki();
////    Naruto.nome = "Naruto Uzumaki";
////    Naruto.aldeia = "Aldeia da folha";
////  Naruto.idade = 17;
////  Naruto.ModoSabioAtivado();

////   Orochimaru Orochi = new Orochimaru();
////    Orochi.nome = "Orochimaru";
////  Orochi.aldeia = "Um lugar por ai";
////   Orochi.idade = 19;
////   Orochi.LancarVariasLaminas();

////   Higua HYa = new Higua();
////   HYa.nome = "AYUA";
////    HYa.aldeia = "Um bom lugar";
////   HYa.idade = 12;
////   HYa.BicuganAtivado();

////  Boruto Boruto = new Boruto();
////   Boruto.nome = "Boruto Uzumaki";
////   Boruto.aldeia = "Aldeia da folha";
////   Boruto.idade = 12;

//aplicando metodos aos seus objetos
//Naruto.ShariganAtivado();
//String chamandoMetodo =  Naruto.EuSouUmNinja();
// System.out.println(chamandoMetodo);

//int quantoTempoFalta = Naruto.anosParaSeTornarHokage(20);
// System.out.println("Voce tem: " + Naruto.idade + "então falta no minimo: " + quantoTempoFalta + "anos para voce se tornar Hokage"  );
