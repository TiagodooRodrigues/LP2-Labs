public class Aluno {
    String nome;
    int nota;
    String nacionalidade;

    public Aluno(String nome, int nota, String nacionalidade) {
        this.nome = nome;
        this.nota = nota;
        this.nacionalidade = nacionalidade;
    }
    String getNome() {
        return this.nome;
    }
    public int getNota() {
        return this.nota;
    }
    public String getNacionalidade() {
        return this.nacionalidade;
    }
    boolean estaAprovado() {
        return this.nota >= 10;
    }
    public String toString() {
        return this.nome + " : " + this.nacionalidade + " : " + this.nota;
    }
}
