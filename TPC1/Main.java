package TPC1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

class Porta {
    Boolean porta;
    void registarPorta(boolean estadoPorta) {
        porta = estadoPorta;
    }
    void abrir() {
        porta = true;
    }
    void fechar() {
        porta = false;
    }
}
class Pessoa {
    int piso;
    void registarPiso(int pisoPedido) {
        piso = pisoPedido;
    }
}
class SensorPeso {
    int peso;
    void registarPeso( int pesoMedido) {
        peso = pesoMedido;
    }
    Integer calculoPeso(int pesoTotal) {
        return pesoTotal + peso;
    }
}
class Elevador {

    HashMap<Pessoa,SensorPeso> pessoas;
    int pesoTotalElevador;
    int pisoAtual;

    void registarCapacidadeTotal(int peso) {
        pesoTotalElevador = peso;
    }
    void registarPisoAtual(int piso) {
        pisoAtual = piso;
    }
    void registarPessoas (HashMap<Pessoa,SensorPeso> persons) {
        pessoas = persons;
    }

    Integer pesoElevadorAtual() {
        int counter  = 0;
        for ( SensorPeso peso : pessoas.values()) {
            counter += peso.peso;
        }
        return counter;
    }
    void deslocar(int piso) {
        pisoAtual = piso;
    }
}
public class Main {
        public static void main(String[] args) {
            Pessoa p1 = new Pessoa();
            p1.piso = 5;
            SensorPeso Sp1 = new SensorPeso();
            Sp1.peso = 100;
        }
}