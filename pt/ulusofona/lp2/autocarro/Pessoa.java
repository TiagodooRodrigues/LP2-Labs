package pt.ulusofona.lp2.autocarro;

import pt.ulusofona.lp2.autocarro.Bilhete;

public class Pessoa {
    String nome;
    Bilhete bilhete;

    public Pessoa(String nome) {
        this.nome = nome;
    }
    void setBilhete(Bilhete bilhete){
        this.bilhete = bilhete;
    }

    void adquirir( Bilhete bilhete) {
        this.bilhete = bilhete;
    }
    boolean temBilhete() {
        return this.bilhete != null;
    }

    public String toString() {
        if(this.bilhete == null){
            return nome + " - " + "s/ bilhete";
        } else {
            return nome + " - " + bilhete.id;
        }
    }
}
