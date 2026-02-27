package FichaUsers;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    static ArrayList<Utilizador> utilizadoresDoSistema() {
        Utilizador user1 = new Utilizador();
        user1.primeiroNome = "Tiago";
        user1.ultimoNome = "Rodrigues";
        user1.username = "Doo";
        user1.email = "tiagorodrigues@gmai.com";
        user1.password = "20valores";
        Utilizador user2 = new Utilizador("Diogo","Modesto");
        user2.email = "diogoModesto@gmail.com";
        user2.username = "DiogoModesto";
        user2.password = "Cagon";
        Utilizador user3 = new Utilizador("Rui","Ingres","ruingres@gmail.com","RuiIngres","pobredeCascais");
        Utilizador user4 = new Utilizador("Joao","Rodrigues","joaorodrigues@gmail.com","Hades","javardao");
        ArrayList<Utilizador> users = new ArrayList<>();
        users.add(user1);
        users.add(user2);
        users.add(user3);
        users.add(user4);
        return users;
    }
    static String imprimirUtilizador(Utilizador obj) {
        return obj.primeiroNome + " " + obj.ultimoNome + " ("+obj.email + " " + obj.username + ")";
    }
    static Boolean temEmail(Utilizador obj) {
        return obj.email != null && !obj.email.equals("");
    }
    static Boolean autenticar(Utilizador obj, String password) {
        if (obj.autenticacao >= 3 || obj.bloqueado) {
            obj.bloqueado = true;
            return false;
        }
        if (obj.password.equals(password)) {
            return true;
        } else {
            obj.autenticacao++;
            return false;
        }
    }
    static Boolean utilizadorBloqueado(Utilizador obj) {
        return obj.bloqueado;
    }
    static void desbloquearUtilizador(Utilizador obj) {
        obj.bloqueado = false;
        obj.autenticacao = 0;
    }
    static boolean alfanumeric(String password) {
        String regex = "^(?=.*[a-zA-Z])(?=.*[0-9])[A-Za-z0-9]+$";
        Pattern p = Pattern.compile(regex);
        if (password == null) {
            return false;
        }
        Matcher m = p.matcher(password);
        return m.matches();
    }
    static boolean validarPass(String password) {
        if (!alfanumeric(password)) {
            for (int i = 0; i < password.length() ; i++) {
                if (!Character.isLetterOrDigit(password.charAt(i))) {
                    return true;
                }
            }
            return false;
        } else {
            return true;
        }
    }
    static Boolean temPasswordFraca(Utilizador obj) {
        if (obj.password == null || obj.password.length() < 6 || !validarPass(obj.password)) {
            return true;
        } else {
            return false;
        }
    }
    static Boolean emailExistente(ArrayList<Utilizador> utilizadores, String email) {
        for ( Utilizador utilizador : utilizadores) {
            if (utilizador.email.equals(email)) {
                return true;
            }
        }
        return false;
    }
    static ArrayList<String> obterEmails(ArrayList<Utilizador> utilizadores) {
        ArrayList<String> mails = new ArrayList<>();
        for ( Utilizador user : utilizadores) {
            if (!user.email.equals("")) {
                mails.add(user.email);
            }
        }
        return mails;
    }
    public static void main(String[] args) {
    }
}
