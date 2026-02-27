package pt.ulusofona.lp2.autocarro;

import java.util.ArrayList;
import java.util.HashSet;

public class Autocarro {
    ArrayList<Paragem> percurso = new ArrayList<>();
    ArrayList<Pessoa> passageiros = new ArrayList<>();
    int capacidade;

    public Autocarro(int capacidade) {
        this.capacidade = capacidade;
    }
    void setPercurso(ArrayList<Paragem> percurso) {
        this.percurso = percurso;
    }
    void adicionarParagem(Paragem paragem) {
        percurso.add(paragem);
    }
    String imprimirPercurso() {
        StringBuilder resultado = new StringBuilder();
        if (percurso.size() == 0) {
            return "";
        } else {
            for (Paragem paragem : percurso) {
                resultado.append(paragem);
                if (!paragem.localizacao.equals(percurso.get(percurso.size()-1).localizacao)) {
                    resultado.append(" » ");
                }
            }
        }
        return resultado.toString();
    }
    boolean entrar(Pessoa pessoa) {
       if (passageiros.size() + 1 > capacidade) { // ultrapassa capacidade
           return false;
       }
       if (!pessoa.temBilhete()) { // nao tem bilhete
           return false;
       }
       passageiros.add(pessoa);
       return true;
    }
    boolean passaNaParagem(String localizacao) {
        for (Paragem paragem : percurso) {
            if(paragem.localizacao.equals(localizacao)) {
                return true;
            }
        }
        return false;
    }
    boolean temLigacao(Autocarro outro){
        if (this.percurso.get(percurso.size() -1).localizacao.equals(outro.percurso.get(0).localizacao)){
            return true;
        } else {
            return false;
        }
    }
    boolean temParagensComuns(Autocarro outro){
        for (Paragem paragem : this.percurso) {
            for(Paragem paragem1 : outro.percurso) {
                if (paragem.localizacao.equals(paragem1.localizacao)){
                    return true;
                }
            }
        }
        return false;
    }
    boolean mesmoPercurso(Autocarro outro) {
        ArrayList<String> percuso1 = new ArrayList<>();
        ArrayList<String> percuso2 = new ArrayList<>();
        for (Paragem paragem : this.percurso) {
            percuso1.add(paragem.localizacao);
        }
        for (Paragem paragem : outro.percurso) {
            percuso2.add(paragem.localizacao);
        }
        return percuso1.equals(percuso2);
    }
    HashSet<Paragem> paragensComuns(Autocarro outro) {
        HashSet<Paragem> paragems = new HashSet<>();
        for (Paragem paragem : this.percurso) {
            for(Paragem paragem1 : outro.percurso) {
                if (paragem.localizacao.equals(paragem1.localizacao)){
                    paragems.add(paragem);
                }
            }
        }
        return paragems;
    }
public String toString() {
        if (passageiros == null && percurso == null) {
            return capacidade + " | " + "vazio" + " | "+ "s/ percurso";
        }
        if (passageiros.size() == 0 && percurso.size() == 0) {
        return capacidade + " | " + "vazio" + " | "+ "s/ percurso";
        }
        if(passageiros.size() == 0) {
            StringBuilder resultado = new StringBuilder();
            for (Paragem paragem : percurso) {
                resultado.append(paragem);
                if (!paragem.localizacao.equals(percurso.get(percurso.size()-1).localizacao)) {
                    resultado.append(" » ");
                }
            }
        return capacidade + " | " + "vazio" + " | " + resultado;
    }
        if (percurso == null || percurso.size() == 0) {
            return capacidade + " | " + passageiros.size() + " | " + "s/ percurso";
        }
    StringBuilder resultado = new StringBuilder();
    for (Paragem paragem : percurso) {
        resultado.append(paragem);
        if (!paragem.localizacao.equals(percurso.get(percurso.size()-1).localizacao)) {
            resultado.append(" » ");
        }
    }
        return capacidade + " | " + passageiros.size() + resultado;
}
}
