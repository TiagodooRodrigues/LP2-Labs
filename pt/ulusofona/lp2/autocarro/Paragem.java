package pt.ulusofona.lp2.autocarro;

public class Paragem {
    String localizacao;

    public Paragem(String localizacao) {
        this.localizacao = localizacao;
    }

    boolean temNome (String nome) {
        return nome.equals(this.localizacao);
    }
    void registarNome(String nome) {
        this.localizacao = nome;
    }
    public String toString(){
        return localizacao;
    }
}
