package Revisoes.Ficha3;

import java.util.ArrayList;
import java.util.HashMap;

public class Main {
    static ArrayList meusColegas() {
       ArrayList<Pessoa> colegas = new ArrayList<>();
       colegas.add(new Pessoa("Ruben","Amorim",12));
       colegas.add(new Pessoa("Joao","Palhinha",6));
       colegas.add(new Pessoa("Nuno","Mendes",3));
       return colegas;
    }
    static HashMap meusAlunos() {
        HashMap<Integer, Pessoa> dicionario = new HashMap<Integer, Pessoa>();
        dicionario.put(10, (Pessoa) meusColegas().get(0));
        dicionario.put(20, (Pessoa) meusColegas().get(1));
        dicionario.put(30, (Pessoa) meusColegas().get(2));
        return dicionario;
    }
    static boolean existePessoaEmAL(ArrayList<Pessoa> pessoas, Pessoa p) {
        if (pessoas == null || p ==  null) {
            return false;
        }
        for(int i = 0 ; i < pessoas.size() ; i++ ) {
            if (pessoas.get(i).nrBI == p.nrBI) {
                return true;
            }
        }
        return false;
    }
    static HashMap tornarHM(Pessoa[] pessoas) {
        int count = 0 ;
        HashMap<String, Integer> dicionario = new HashMap<String, Integer>();
        for ( Pessoa pessoa : pessoas) {
            for (Pessoa pessoa1 : pessoas) {
                if ( pessoa.nome.equals(pessoa1.nome)) {
                    count++;
                }
            }
            dicionario.put(pessoa.nome,count);
            count = 0;
        }
        return dicionario;
    }
    public static void main(String[] args) {
    }
}
