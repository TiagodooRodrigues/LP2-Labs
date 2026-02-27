package Ficha7;

public class Produto {
    String titulo;
    int peso;
    int preco;
    int stock;
    boolean faltaStock() {
        return stock < 3;
    }
    public Produto(String titulo, int peso, int preco, int stock) {
        this.titulo = titulo;
        this.peso = peso;
        this.preco = preco;
        this.stock = stock;
    }
}
