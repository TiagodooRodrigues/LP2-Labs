package FichaPoliformia;

public abstract class Veiculo {
    boolean ligado;

    public void ligar() {
        this.ligado = true;
    }
    public void desligar() {
        this.ligado = false;
    }
    abstract void mover();
    public boolean isLigado() {
        return this.ligado;
    }
}
class Aviao extends Veiculo {
    @Override
    void mover() {
        if(isLigado()) {
            System.out.println("A mover o aviao");
        } else {
            System.out.println("Nao posso mover um aviao desligado");
        }
    }
}
class BarcoRemos extends Veiculo {
    @Override
    void mover() {
        System.out.println("A mover o barco a remos");
    }
}
class Bicleta extends Veiculo {
    @Override
    void mover() {
        System.out.println("A mover a bicicleta");
    }
}
class Carro extends Veiculo {
    @Override
    void mover() {
        if(isLigado()) {
            System.out.println("A mover o carro");
        } else {
            System.out.println("Nao posso mover um carro desligado");
        }
    }
}
class Mota extends Veiculo {
    @Override
    void mover() {
        if(isLigado()) {
            System.out.println("A mover a mota");
        } else {
            System.out.println("Nao posso mover uma mota desligada");
        }
    }
}
