package Ficha8;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Utilizador {
    String primeiroNome;
    String ultimoNome;
    String email;
    String username;
    String pass;
    int autenticacao;
    boolean bloqueado;

    public Utilizador() {
    }

    public Utilizador(String nome1 , String nome2) {
        this.primeiroNome = nome1;
        this.ultimoNome = nome2;
    }

    public Utilizador(String primeiroNome, String ultimoNome, String email, String username, String password) {
        this.primeiroNome = primeiroNome;
        this.ultimoNome = ultimoNome;
        this.email = email;
        this.username = username;
        this.pass= password;
    }
    String imprimirUtilizador() {
        return primeiroNome + " " + ultimoNome + " ("+email + " " + username + ")";
    }
    Boolean temEmail() {
        return email != null && !email.equals("");
    }
    Boolean autenticar(String password) {
        if (autenticacao >= 3 || bloqueado) {
            bloqueado = true;
            return false;
        }
        if (pass.equals(password)) {
            return true;
        } else {
            autenticacao++;
            return false;
        }
    }
    Boolean utilizadorBloqueado() {
        return bloqueado;
    }
    void desbloquearUtilizador() {
        bloqueado = false;
        autenticacao = 0;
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
     Boolean temPasswordFraca() {
        if (pass == null || pass.length() < 6 || !validarPass(pass)) {
            return true;
        } else {
            return false;
        }
    }
}
