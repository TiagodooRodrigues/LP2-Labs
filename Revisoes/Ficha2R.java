package Revisoes;

public class Ficha2R {
    static Pessoa[] tresAmigos() {
        Pessoa pessoa1 = new Pessoa();
        pessoa1.nome = "Frederico";
        pessoa1.apelido = "Varandas";
        Pessoa pessoa2 = new Pessoa("Joao","Palhinha");
        Pessoa pessoa3 = new Pessoa("Ruben","Amorim");
        return new Pessoa[]{pessoa1,pessoa2,pessoa3};
    }
    public static void main(String[] args) {
        for ( Pessoa pessoa : tresAmigos()) {
            System.out.println(pessoa);
        }
    }
}
