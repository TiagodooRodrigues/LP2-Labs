package pt.ulusofona.deisi.lp2.guiaoElevador;

public class SensorPeso {
    int pesoActual;

    public void sensorPeso() {
        pesoActual = 0;
    }

    public int obterLeituraPesoActual() {
        return pesoActual;
    }

    public void acrescentaPeso(int peso) {
        pesoActual +=peso;
    }

    public void retiraPeso(int peso) {
        pesoActual-= peso;
    }
}
