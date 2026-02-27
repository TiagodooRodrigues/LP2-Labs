package pt.ulusofona.deisi.lp2.miniTeste2;

class Garagem extends Imovel {
    int nrPiso = -1;
    public Garagem(String id, Integer area) {
        super(id, area);
        valorBase();
    }
    @Override
    public int calcularValorCondominio() {
        return this.valor + area * 3 + Math.abs(this.nrPiso) * 2;
    }
    @Override
    public void valorBase() {
        this.valor = 70;
    }
}
