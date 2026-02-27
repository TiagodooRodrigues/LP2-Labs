package pt.ulusofona.lp2.autocarro;

import pt.ulusofona.lp2.autocarro.Autocarro;

import java.util.ArrayList;
import java.util.HashMap;

public class Main {
    static Autocarro autocarroUrbano() {
        Autocarro autocarro = new Autocarro(30);
        Paragem rossio = new Paragem("Rossio");
        Paragem entrecampos = new Paragem("Entrecampos");
        Paragem campoGrande = new Paragem("Campo Grande");
        autocarro.adicionarParagem(rossio);
        autocarro.adicionarParagem(entrecampos);
        autocarro.adicionarParagem(campoGrande);
        return autocarro;
    }
    static Autocarro autocarroSuburbano(){
        Autocarro autocarro = new Autocarro(27);
        ArrayList<Paragem> paragems = new ArrayList<>();
        Paragem rossio = new Paragem("Rossio");
        paragems.add(rossio);
        Paragem entrecampos = new Paragem("Entrecampos");
        paragems.add(entrecampos);
        Paragem campoGrande = new Paragem("Campo Grande");
        paragems.add(campoGrande);
        Paragem benfica = new Paragem("Benfica");
        paragems.add(benfica);
        autocarro.setPercurso(paragems);
        return autocarro;
    }
    static ArrayList<Autocarro> doisAutocarros() {
        ArrayList<Autocarro> autocarros = new ArrayList<>();
        autocarros.add(autocarroUrbano());
        autocarros.add(autocarroSuburbano());
        return autocarros;
    }
    static HashMap<Integer, Autocarro> autocarrosPorID() {
        HashMap<Integer,Autocarro> mapa = new HashMap<>();
        mapa.put(100,autocarroUrbano());
        mapa.put(200,autocarroSuburbano());
        return mapa;
    }

    public static void main(String[] args) {
        System.out.println(autocarroUrbano());
        System.out.println(autocarroSuburbano());
        System.out.println(autocarrosPorID());
        System.out.println(doisAutocarros());
    }
}
