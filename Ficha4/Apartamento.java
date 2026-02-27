package Ficha4;

public class Apartamento {
    String rua;
    int nrPorta;
    String localidade;
    String pais;

    public Apartamento(String rua, int nrPorta, String localidade, String pais) {
        this.rua = rua;
        this.nrPorta = nrPorta;
        this.localidade = localidade;
        this.pais = pais;
    }

    @Override
    public String toString() {
        return rua + " " + nrPorta + ", " + localidade + ", " + pais;
    }
}
