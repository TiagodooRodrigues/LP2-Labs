package pt.ulusofona.deisi.lp2.guiaoElevador;

public class Pessoa {
    String nome;
    int peso;

    public String obterNome(String nome){
       return nome;
    }

    public Pessoa(String nome, int peso) {
        this.nome = nome;
        this.peso = peso;
    }

    public int obterPeso(){
        return peso;
    }
}
