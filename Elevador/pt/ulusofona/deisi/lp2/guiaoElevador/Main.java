package pt.ulusofona.deisi.lp2.guiaoElevador;
import java.util.ArrayList;

public class Main {
    ArrayList<Elevador> elevadoresDoMeuPredio(){
        ArrayList<Elevador> elevadores = new ArrayList<>();
        Elevador elevador1 = new Elevador(5,350);
        elevador1.abrirPorta();
        Elevador elevador2 = new Elevador(3,250);
        Pessoa pessoa1 = new Pessoa("Artolas",75);
        Pessoa pessoa2 = new Pessoa("Joaninha",80);
        elevador2.ocupantes.add(pessoa1);
        elevador2.ocupantes.add(pessoa2);
        elevador2.fecharPorta();

        elevadores.add(elevador1);
        elevadores.add(elevador2);
        return elevadores;
    }
    public static void main(String[] args) {

    }
}
