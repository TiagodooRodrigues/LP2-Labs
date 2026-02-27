package pt.ulusofona.deisi.lp2.guiaoElevador;

import java.util.ArrayList;

public class Elevador {
    Porta porta;
    ArrayList<Pessoa> ocupantes;
    int capacidade;
    int pesoMaximo;
    SensorPeso sensor;

    public Elevador(int capacidade, int pesoMaximo) {
        this.capacidade = capacidade;
        this.pesoMaximo = pesoMaximo;
        sensor =   new SensorPeso();
        ocupantes =new ArrayList<>();
        porta = new Porta();
    }

    boolean entrar(Pessoa pessoa) {
        if (capacidade - 1 >= 0) {
            sensor.pesoActual += pessoa.peso;
            if (sensor.pesoActual < pesoMaximo) {
                return true;
            }
            return false;
        }
        return false;
    }

    String estadoPorta(Porta porta){
        String escreve;
        if (porta.estaAberta()){
           escreve = "Porta aberta";
        }else {
           escreve = "Porta fechada";
        }
        return escreve;
    }

    public void abrirPorta(){
        porta.abrir();
    }

    public void fecharPorta(){
        porta.fechar();
    }

    public void mostrarLimites(){
        System.out.println("Peso Máximo: "+pesoMaximo+" (Kg)");
        System.out.println("Capacidade Máxima: "+capacidade+" (pessoas)");
    }

    public void mostrarOcupantes(){
        if (ocupantes != null) {
            if (ocupantes.size() > 0) {
                for (Pessoa pessoa : ocupantes) {
                    System.out.println(pessoa.nome);
                }
            }
        }
        else {
            System.out.println("O elevador encontra-se vazio neste momento.");
        }
    }

    public String toString() {
        if (ocupantes.size() <= 0){
            return "O elevador encontra-se vazio";
        }
        String utilizadores;
        utilizadores = "Peso Máximo:"+pesoMaximo+"(Kg)\n"+
                "Capacidade Máxima: "+capacidade+" (pessoas)"+
                "Ocupantes:";
            for (Pessoa pessoa:ocupantes) {
                utilizadores += pessoa.nome+pessoa.peso+"\n";
            }
            return utilizadores;
        }
    }
