package Ficha7;

import Ficha7.Main;
import org.junit.Test;

import static org.junit.Assert.assertEquals;


public class TestMain {
    @Test
    public void test01() {
        Main.reset();
        Main.adicionarProduto("Bola",20,50,100);
        String resultadoReal = Main.obterInformacaoProdutos().get(0);
        String resultadoEsperado = "Bola 20 50 100";
        assertEquals(resultadoEsperado,resultadoReal);
    }
    @Test
    public void faltaStock01() {
        Main.adicionarProduto("Bola",20,50,100);
        Main.adicionarProduto("Tenis",20,29,3);
        Main.adicionarProduto("PC",300,1500,1);
        Main.adicionarProduto("Televisao",20,29,4);
        System.out.println(Main.faltaDeStock());
        Main.removerStock("Televisao",2);
        System.out.println(Main.faltaDeStock());
    }
}
