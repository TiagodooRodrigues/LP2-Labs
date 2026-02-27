package pt.ulusofona.lp2.homeBanking;

public class Main {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria(0);
        conta.levantar(-1); // nao deveria permitir levantar -1;
        System.out.println(conta.getSaldo());
        conta = new ContaBancaria(10);
        System.out.println(conta.levantar(0)); // deveria permitir levantar quantidade diferente de zero
    }
}
