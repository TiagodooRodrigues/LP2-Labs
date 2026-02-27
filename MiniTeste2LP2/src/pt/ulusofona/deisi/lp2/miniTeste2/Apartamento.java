package pt.ulusofona.deisi.lp2.miniTeste2;

class Apartamento extends Imovel {
    public Apartamento(String id, Integer area, Integer piso, Integer assoalhadas) {
        super(id, area);
        this.piso = piso;
        this.assoalhadas = assoalhadas;
        valorBase();
    }
    int piso;
    int assoalhadas;
    public int getNrAssoalhadas() {
        return this.assoalhadas;
    }
    @Override
    public int calcularValorCondominio() {
        return this.valor + this.area * 4+ this.piso * 3 + assoalhadas * 2;
    }
    @Override
    public void valorBase() {
        this.valor = 150;
    }
}
