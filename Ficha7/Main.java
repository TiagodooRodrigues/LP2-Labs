package Ficha7;

import Ficha7.Loja;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

public class Main {
   public static Loja loja = new Loja();
    static void adicionarProduto(String titulo, int peso, int preco, int stockInicial) {
        Produto produto = new Produto(titulo,peso,preco,stockInicial);
        loja.produtos.add(produto);
    }
    static void removerProduto(String titulo) {
        loja.produtos.removeIf(produto -> produto.titulo.equals(titulo));
    }
    static String nrProdutos() {
        return String.valueOf(loja.produtos.size());
    }
    static void adicionarStock(String titulo, int quantidadeAAdicionar) {
        for (Produto produto : loja.produtos) {
            if (produto.titulo.equals(titulo)) {
                produto.stock += quantidadeAAdicionar;
            }
        }
    }
    static void removerStock(String titulo, int quantidadeARemover) {
        for (Produto produto : loja.produtos) {
            if (produto.titulo.equals(titulo)) {
                produto.stock -= quantidadeARemover;
                if (produto.stock < 0) { // nao pode haver stock abaixo de zero
                    produto.stock = 0;
                }
            }
        }
    }
    static String obterStock(String titulo) {
            for (Produto produto : loja.produtos) {
                if (produto.titulo.equals(titulo)) {
                    return String.valueOf(produto.stock);
                }
            }
            return String.valueOf(0);
        }

    static ArrayList<String> obterTitulosProdutos() {
        ArrayList<String> titulosProdutos = new ArrayList<>();
        for (Produto produto : loja.produtos) {
            titulosProdutos.add(produto.titulo);
        }
        return titulosProdutos;
    }
    static ArrayList<String> obterInformacaoProdutos() {
        ArrayList<String> produtos = new ArrayList<>();
        for (Produto produto : loja.produtos) {
            produtos.add(produto.titulo + " " + produto.peso + " " + produto.preco + " " + produto.stock);
        }
        return produtos;
    }
    static String precoDoMaisBarato() {
        ArrayList<Integer> produtos = new ArrayList<>();
        for (Produto produto : loja.produtos) {
            produtos.add(produto.preco);
        }
        return String.valueOf(Collections.min(produtos));
    }
    static String maisBarato() {
        ArrayList<Produto> copia = new ArrayList<>();
        copia.addAll(loja.produtos);
        Collections.sort(copia, Comparator.comparing((Produto produto1) -> produto1.preco));
        return String.valueOf(copia.get(0).titulo);
    }
    static ArrayList<String> osMaisBaratos() {
        ArrayList<Produto> copia = new ArrayList<>();
        copia.addAll(loja.produtos);
        Collections.sort(copia, Comparator.comparing((Produto produto1) -> produto1.preco));
        int precoMaisBaixo = copia.get(0).preco;
        ArrayList<String> produtos = new ArrayList<>();
        for (Produto produto : loja.produtos) {
            if (precoMaisBaixo == produto.preco) {
                produtos.add(produto.titulo);
            }
        }
        return produtos;
    }
    static String valorTotalEmLoja() {
        int valorTotal = 0;
        for (Produto produto : loja.produtos) {
            valorTotal = valorTotal + produto.stock * produto.preco;
        }
        return String.valueOf(valorTotal);
    }
    static HashMap<String, Integer> faltaDeStock() {
        HashMap<String, Integer> mapa = new HashMap<>();
        for (Produto produto : loja.produtos) {
            if (produto.faltaStock()) {
                mapa.put(produto.titulo,produto.stock);
            }
        }
        return mapa;
    }
    static void reset() {
        loja.produtos.clear();
    }
    public static void main(String[] args) {
    }
}
