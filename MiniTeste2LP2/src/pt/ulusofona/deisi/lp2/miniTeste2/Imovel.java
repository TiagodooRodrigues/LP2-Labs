package pt.ulusofona.deisi.lp2.miniTeste2;

public abstract class Imovel {
    String id;
    Integer area;
    Integer valor;

    public Imovel(String id, Integer area) {
        this.id = id;
        this.area = area;
    }
    abstract public int calcularValorCondominio();
    abstract public void valorBase();
    public String getId(){
        return this.id;
    }
    public int valorTotal() {
        return calcularValorCondominio();
    }
    boolean pagoMaisQue(Imovel outroImovel){
        return this.calcularValorCondominio() > outroImovel.calcularValorCondominio();
    }
}