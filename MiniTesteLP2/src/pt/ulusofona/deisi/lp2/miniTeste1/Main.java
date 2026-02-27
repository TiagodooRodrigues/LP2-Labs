package pt.ulusofona.deisi.lp2.miniTeste1;
public class Main {
    public static ContentorDeLiquido contentorComMaisEspaco(ContentorDeLiquido c1, ContentorDeLiquido c2){
        if ( c1.capacidadeMaxima - c1.capacidade > c2.capacidadeMaxima - c2.capacidade){
            return c1;
        } else {
            return c2;
        }
    }
    public static void main(String[] args) {
        ContentorDeLiquido c10 = new ContentorDeLiquido(40);
        ContentorDeLiquido c20 = new ContentorDeLiquido(90);
        System.out.println(c20.adicionarLiquido("leite",20));
    }
}
