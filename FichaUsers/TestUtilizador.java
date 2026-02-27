package FichaUsers;

import FichaUsers.Main;
import org.junit.Test;

import static org.junit.Assert.*;

public class TestUtilizador {
    @Test
    public void test01() {
        Utilizador user = new Utilizador("Rui","Ingres","ruingres@gmail.com","RuiIngres","pobredeCascais");
        assertTrue(Main.temPasswordFraca(user));
        Utilizador user2 = new Utilizador("Rui","Ingres","ruingres@gmail.com","RuiIngres","pobre1");
        assertFalse(Main.temPasswordFraca(user2));
    }
    @Test
    public void autenticacao() {
        Utilizador user = new Utilizador();
        user.primeiroNome = "Tiago";
        user.ultimoNome = "Exemplo";
        user.password = "Banana1?";
        assertFalse(Main.autenticar(user,"Pedro"));
        assertTrue(Main.autenticar(user,"Banana1?"));
        assertFalse(Main.autenticar(user,"Pedro"));
        assertFalse((Main.autenticar(user,"Pedro")));
        System.out.println(user.autenticacao);
        assertFalse(Main.autenticar(user,"Banana1?")); // mesmo com a pass certa , ja errou 3 vezes
        Main.desbloquearUtilizador(user); // desbloquei o user e reset numero tentativas
        assertTrue(Main.autenticar(user,"Banana1?"));
        assertFalse(Main.utilizadorBloqueado(user));
    }
}
