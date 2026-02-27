package Revisoes;

public class Pessoa {
    String nome;
    String apelido;

    public Pessoa(String nome, String apelido) {
        this.nome = nome;
        this.apelido = apelido;
    }
    public Pessoa() {
    }
    public String toString() {
        return "Bom dia, chamo-me: " + nome + " " + apelido;
    }
}
