package pt.ulusofona.deisi.lp2.miniTeste2;

import pt.ulusofona.deisi.lp2.miniTeste2.Imovel;

class Loja extends Imovel {
    public Loja(String id, Integer area, Integer nrFrentes, Integer nrPortas) {
        super(id, area);
        this.nrFrentes = nrFrentes;
        this.nrPortas = nrPortas;
        valorBase();
    }

    int nrFrentes;
    int nrPortas;
    public int getNrFrentes() {
        return this.nrFrentes;
    }
    @Override
    public int calcularValorCondominio() {
        return this.valor + this.area * 4 + this.nrFrentes * 2 + this.nrPortas * 2;
    }

    @Override
    public void valorBase() {
        this.valor = 120;
    }
}