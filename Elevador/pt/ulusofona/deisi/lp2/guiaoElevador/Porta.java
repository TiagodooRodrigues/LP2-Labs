package pt.ulusofona.deisi.lp2.guiaoElevador;

public class Porta {
    boolean aberta;

    static boolean estadoPorta(boolean aberta) {
        if (aberta) {
            return true;
        } else {
            return false;
        }
    }
    public void abrir() {
        aberta = true;
    }
    public void fechar() {
        aberta = false;
    }
    public boolean estaAberta() {
        return aberta;
    }
}
