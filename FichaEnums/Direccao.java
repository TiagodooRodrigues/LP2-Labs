package FichaEnums;

public enum Direccao {
    NORTE ("Norte"),
    NORDESTE("Nordeste"),
    ESTE ("Este"),
    SUDESTE("Sudeste"),
    SUL("Sul"),
    SUDOESTE("Sudoeste"),
    OESTE ("Oeste"),
    NOROESTE("Noroeste");
    String nome;
    Direccao(String direccao) {
        this.nome = direccao;
    }
    @Override
    public String toString() {
        return nome;
    }
}
