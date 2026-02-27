package Ficha8;

import java.util.ArrayList;

public class Main {
    static ArrayList<Utilizador> utilizadoresDoSistema() {
        Utilizador user1 = new Utilizador();
        user1.primeiroNome= "Tiago";
        user1.ultimoNome = "Rodrigues";
        user1.username = "Doo";
        user1.email = "tiagorodrigues@gmai.com";
        user1.pass= "20valores";
        Utilizador user2 = new Utilizador("Diogo","Modesto");
        user2.email = "diogoModesto@gmail.com";
        user2.username = "DiogoModesto";
        user2.pass = "Cagon";
        Utilizador user3 = new Utilizador("Rui","Ingres","ruingres@gmail.com","RuiIngres","pobredeCascais");
        ArrayList<Utilizador> users = new ArrayList<>();
        users.add(user1);
        users.add(user2);
        users.add(user3);
        return users;
    }
    static Boolean emailExistente(ArrayList<Utilizador> utilizadores, String email) {
        for ( Utilizador utilizador : utilizadores) {
            if (utilizador.temEmail()) {
                if (utilizador.email.equals(email)) {
                    return true;
                }
            }
        }
        return false;
    }
    static ArrayList<String> obterEmails(ArrayList<Utilizador> utilizadores) {
        ArrayList<String> mails = new ArrayList<>();
        for ( Utilizador user : utilizadores) {
            if (user.temEmail()) {
                mails.add(user.email);
            }
        }
        return mails;
    }

    public static void main(String[] args) {

    }
}
