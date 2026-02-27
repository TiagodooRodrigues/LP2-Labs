package Ficha4;

import Ficha4.Apartamento;
import Ficha4.Pessoa;
import org.junit.Test;

import static org.junit.Assert.*;

public class TestFicha4 {
    @Test
    public void test01Apartamento() {
        Apartamento apt = new Apartamento("Rua das Gaivotas", 2, "Lisboa", "Portugal");
        String morada = "Rua das Gaivotas 2, Lisboa, Portugal";
        assertEquals(morada, apt.toString());
    }
    @Test
    public void test02Pessoa() {
        Pessoa pessoa = new Pessoa("Tiago","Rodrigues");
        String tiago = "Tiago Rodrigues | Morada: desconhecida";
        assertEquals(tiago,pessoa.toString());
    }
    @Test
    public void test03Amigos() {
        Pessoa pessoa = new Pessoa("Tiago","Rodrigues");
        String tiago = "Tiago Rodrigues | Morada: desconhecida";
        assertTrue("Invalido",tiago.equals(pessoa.toString()));
    }
    @Test
    public void test04Amigos() {
        Pessoa pessoa = new Pessoa("Tiago","Rodrigues");
        String tiago = "Tiago OutroApelido | Morada : desconhecida";
        assertFalse("Invalido",tiago.equals(pessoa.toString()));
    }
}

