package pt.ulusofona.lp2.homeBanking;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TestContaBancaria {
    @Test
    public void test01Depositar() { //2.1
        ContaBancaria conta = new ContaBancaria (0);
        conta.depositar(100);
        long saldoEsperado = 100;
        long saldoObtido = conta.getSaldo();
        assertEquals(saldoEsperado, saldoObtido);
    }
    @Test
    public void test02Depositar() { //2.4
        ContaBancaria conta = new ContaBancaria (10);
        conta.depositar(100);
        long saldoEsperado = 110;
        long saldoObtido = conta.getSaldo();
        assertEquals(saldoEsperado, saldoObtido);
    }
    @Test
    public void test03Depositar() { //2.3
        ContaBancaria conta = new ContaBancaria (0);
        conta.depositar(-1);
        long saldoEsperado = 0;
        long saldoObtido = conta.getSaldo();
        assertEquals(saldoEsperado, saldoObtido);
    }
    @Test
    public void test01Levantar() { //2.5
        ContaBancaria conta = new ContaBancaria (10);
        boolean saldoEsperado = true;
        boolean saldoObtido = conta.levantar(5);
        assertEquals(saldoEsperado, saldoObtido);
    }
    @Test
    public void test02Levantar() {
        ContaBancaria conta = new ContaBancaria (10);
        boolean saldoEsperado = true;
        boolean saldoObtido = conta.levantar(10);
        assertEquals(saldoEsperado, saldoObtido);
    }
    @Test
    public void test03Levantar() {
        ContaBancaria conta = new ContaBancaria (10);
        boolean saldoEsperado = false;
        boolean saldoObtido = conta.levantar(100);
        assertEquals(saldoEsperado, saldoObtido);
    }
    @Test
    public void test04Levantar() {
        ContaBancaria conta = new ContaBancaria (10);
        boolean saldoEsperado = false;
        boolean saldoObtido = conta.levantar(0);
        assertEquals(saldoEsperado, saldoObtido);
    }

}
