package pt.ulusofona.deisi.lp2.miniTeste1;
class ContentorDeLiquido {
    int capacidade;
    int capacidadeMaxima;
    String liquido = "";
    int operacoes;

    public ContentorDeLiquido(int capacidadeMaxima) {
        this.capacidadeMaxima = capacidadeMaxima;
    }
    Boolean adicionarLiquido(String tipo, int litros) {
        if (capacidade + litros > capacidadeMaxima) {
            return false; // capacidade maxima antigida
        }
        if (liquido.equals("")){
            liquido = tipo;
        }
        if (!(tipo.equals(liquido))) {
            return false; // nao pode ser liquido diferente
        }
        capacidade += litros;
        operacoes++;
        return true;
    }
    public String toString(){
        if (liquido.equals("")) {
            return "?" + " | " + capacidade + " | " + capacidadeMaxima + " | " + operacoes;
        } else {
            return liquido + " | " + capacidade + " | " + capacidadeMaxima + " | " + operacoes;
        }
    }
}