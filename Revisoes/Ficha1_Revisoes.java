package Revisoes;

import java.util.Arrays;

public class Ficha1_Revisoes {
    static long soma(int num1, int num2) {
        return num1 + num2;
    }
    static long soma(int num1, int num2, int num3) {
        return num1 + num2 + num3;
    }
    static String concatena(int num1, int num2) {
        return num1 + " " + num2;
    }
    static int[] criaArray() {
        return new int[5];
    }
    static void preencheArray(int[] numeros) {
        numeros[0] = 4;
        numeros[1] = 9;
        numeros[2] = 9;
        numeros[3] = 7;
    }
    static String converteParaString(int[] numeros) {
        return Arrays.toString(numeros);
    }
    static long soma(int[] numeros) {
        if (numeros == null || numeros.length == 0) {
            return 0;
        }
        return Arrays.stream(numeros).sum();
    }
    static long maior(int[] numeros) {
        if (numeros.length == 0) {
            return 0;
        }
        return Arrays.stream(numeros).max().getAsInt();
    }
}
