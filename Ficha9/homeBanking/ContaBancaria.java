package pt.ulusofona.lp2.homeBanking;
public class ContaBancaria {
    private long saldo;
    public ContaBancaria(long saldo) {
        this.saldo = saldo;
    }
    public long getSaldo() {
        return saldo;
    }
    public void depositar(long valor) {
        saldo = saldo + valor;
    }
    public boolean levantar(long valor) {
        if (valor > saldo) {
        return false;
        }
    else {
        saldo = saldo - valor;
        return true;
    }
    }
    public boolean transferirPara(ContaBancaria contaDestino, long valor) {
        saldo = saldo - (valor + 2); contaDestino.saldo += valor; return true;
    }
}