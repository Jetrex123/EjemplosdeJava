package PracticaEnClase.Funciones;

import java.util.Scanner;

public class Funcion16 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Dime el valor de A");
        int a = input.nextInt();

        System.out.println("Dime el valor de B");
        int b = input.nextInt();

        printArray(creaArray(a,b));
        printArray(invertirarray(creaArray(a,b)));
    }

    public static int[] creaArray(int a, int b) {
        int[] array = new int[b];
        for (int i = 0; i < array.length; i++) {
            array[i] = (int) Math.pow(a,i);
        }
        return array;
    }
    public static int[] invertirarray(int[] array) {
        int[] inversa = new int[array.length];
        for (int i = 0; i < inversa.length; i++) {
            inversa[i] = array[array.length - i - 1];
        }
        return inversa;
    }

    public static void printArray(int[] a) {
        for (int i = 0; i < a.length; i++) {
            System.out.printf("%d : %d.\n", i, a[i]);
        }
    }

}
