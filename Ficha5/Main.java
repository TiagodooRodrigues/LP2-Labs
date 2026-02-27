package Ficha5;

import Ficha5.Animal;

public class Main {
    static Pessoa[] gerarAmigosDosAnimais() {
        Animal cao = new Animal("Bimbo","Cão",12345);
        Animal cavalo = new Animal("Planeta","Cavalo",33333);
        Animal cao2 = new Animal("Alfaiate","Cão",55555);
        Animal papagaio = new Animal("Carapau","Papagaio",44155);
        Pessoa victor = new Pessoa("Victor","Valente",12388193,new Animal[]{cao});
        Pessoa rodrigo = new Pessoa("Rodrigo","Correia",12377341, new Animal[]{cavalo,cao2});
        Pessoa joao = new Pessoa("João","Batalha",12300545, new Animal[]{papagaio});
        return new Pessoa[]{victor,rodrigo,joao};
    }
    static boolean temAnimais(Pessoa pessoa) {
        if (pessoa.animais == null || pessoa.animais.length == 0) {
            return false;
        } else {
            return true;
        }
    }
    static boolean temCaes (Pessoa pessoa) {
        if (pessoa.animais == null) {
            return false;
        }
        for (Animal animal : pessoa.animais) {
            if (animal.especie.equals("Cão")) {
                return true;
            }
        }
        return false;
    }
    static boolean temAnimaisEspecie(Pessoa pessoa, String especie) {
        if (pessoa.animais == null) {
            return false;
        }
        for (Animal animal : pessoa.animais) {
            if (animal.especie.equals(especie)) {
                return true;
            }
        }
        return false;
    }
    static int contarAnimaisEspecie(Pessoa pessoa, String especie) {
        int count = 0;
        if (pessoa.animais == null) {
            return count;
        }
        for (Animal animal : pessoa.animais) {
            if (animal.especie.equals(especie)) {
                count++;
            }
        }
        return count;
    }
    static Pessoa maiorAmigoDosAnimais(Pessoa pessoa1, Pessoa pessoa2) {
        if ( pessoa1.animais == null || pessoa2.animais == null) {
            return null;
        }
        if (pessoa1.animais.length == pessoa2.animais.length) {
            return null;
        }
        if (pessoa1.animais.length > pessoa2.animais.length) {
            return pessoa1;
        } else {
            return pessoa2;
        }
    }
    static Animal[] juntarAnimais(Pessoa[] pessoas) {
        int temp = 0;
        int contadorAnimais = 0;
        for (Pessoa pessoa: pessoas) {
            if (pessoa.animais != null) {
                for (Animal animal : pessoa.animais) {
                    contadorAnimais++;
                }
            }
        }
        Animal[] animals = new Animal[contadorAnimais];
        for (Pessoa pessoa: pessoas) {
            if (pessoa.animais != null) {
                for (Animal animal : pessoa.animais) {
                    animals[temp] = animal;
                    temp++;
                }
            }
        }
        return animals;
    }

    public static void main(String[] args) {
        
    }
}
