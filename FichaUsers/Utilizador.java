package FichaUsers;

public class Utilizador {
    String primeiroNome;
    String ultimoNome;
    String email;
    String username;
    String password;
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
        this.password = password;
    }
}
