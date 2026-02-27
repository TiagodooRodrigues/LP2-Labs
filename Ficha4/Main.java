package Ficha4;

import Ficha4.Apartamento;

import java.util.Arrays;

public class Main {
    static Pessoa[] novosAmigos() {
        Pessoa pessoa = new Pessoa("Joao","Palhinha");
        Apartamento apartamento = new Apartamento("Rua de Alvalade", 1906,"Sporting","Portugal");
        Pessoa pessoa2 = new Pessoa("Ruben","Amorim",apartamento);
        return new Pessoa[]{pessoa,pessoa2};
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(novosAmigos()));
    }
}
