package Ficha5;

import Ficha5.Animal;

public class Pessoa {
    String nome;
    String apelido;
    int nrBI;
    Animal[] animais;

    public Pessoa(String nome, String apelido, int nrBI, Animal[] animais) {
        this.nome = nome;
        this.apelido = apelido;
        this.nrBI = nrBI;
        this.animais = animais;
    }
}
