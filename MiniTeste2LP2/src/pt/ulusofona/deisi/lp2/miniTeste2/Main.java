package pt.ulusofona.deisi.lp2.miniTeste2;

import pt.ulusofona.deisi.lp2.miniTeste2.Apartamento;
import pt.ulusofona.deisi.lp2.miniTeste2.Garagem;
import pt.ulusofona.deisi.lp2.miniTeste2.Imovel;
import pt.ulusofona.deisi.lp2.miniTeste2.Loja;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    static List<Imovel> getImoveisPredio() {
        Apartamento apartamento = new Apartamento("a2200",320,1,3);
        Loja loja = new Loja("4242",120,2,4);
        Garagem garagem = new Garagem("a22004242",100);
        List<Imovel> imoveis = new ArrayList<>();
        imoveis.add(apartamento);
        imoveis.add(loja);
        imoveis.add(garagem);
        return imoveis;
    }
    static int calcMenorValorDeCondominio(List<Imovel> imoveisPredio) {
        imoveisPredio.sort(Comparator.comparing(Imovel:: valorTotal));
        return imoveisPredio.get(0).valorTotal();
    }
}
