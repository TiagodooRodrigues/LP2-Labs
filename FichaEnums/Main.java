package FichaEnums;

import FichaEnums.Direccao;
import FichaEnums.Jogador;

import java.util.ArrayList;

public class Main {
    static Direccao encontrarONorte(){
        return Direccao.NORTE;
    }
    static Jogador obterJogadorViradoParaNorte() {
        Jogador jogador = new Jogador();
        jogador.setDireccao(Direccao.NORTE);
        return jogador;
    }
    static ArrayList<Jogador> getJogadores() {
        ArrayList<Jogador> jogadores = new ArrayList<>();
        Jogador j1 = new Jogador();
        Jogador j2 = new Jogador();
        Jogador j3 = new Jogador();
        Jogador j4 = new Jogador();
        Jogador j5 = new Jogador();
        Jogador j6 = new Jogador();
        Jogador j7 = new Jogador();
        Jogador j8 = new Jogador();
        j1.setDireccao(Direccao.NORTE);
        j2.setDireccao(Direccao.OESTE);
        j3.setDireccao(Direccao.ESTE);
        j4.setDireccao(Direccao.SUL);
        j5.setDireccao(Direccao.SUDOESTE);
        j6.setDireccao(Direccao.SUDESTE);
        j7.setDireccao(Direccao.NOROESTE);
        j8.setDireccao(Direccao.NORDESTE);
        jogadores.add(j1);jogadores.add(j2);jogadores.add(j3);
        jogadores.add(j4);jogadores.add(j5);jogadores.add(j6);
        jogadores.add(j7);jogadores.add(j8);
        return jogadores;
    }
    public static void main(String[] args) {
    }
}
