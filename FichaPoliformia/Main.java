package FichaPoliformia;

import java.util.ArrayList;

public class Main {
    static ArrayList<Veiculo> getVehicles() {
        ArrayList<Veiculo> veiculos = new ArrayList<>();
        Aviao aviao = new Aviao();
        BarcoRemos barcoRemos = new BarcoRemos();
        Bicleta bicleta = new Bicleta();
        Carro carro = new Carro();
        carro.ligar();
        Mota mota = new Mota();
        veiculos.add(aviao);
        veiculos.add(barcoRemos);
        veiculos.add(bicleta);
        veiculos.add(carro);
        veiculos.add(mota);
        return veiculos;
    }
    public static void main(String[] args) {
        for (Veiculo veiculo : getVehicles()) {
            veiculo.mover();
        }
    }
}
