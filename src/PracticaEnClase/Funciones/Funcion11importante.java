package PracticaEnClase.Funciones;

import java.util.Scanner;

public class Funcion11importante {
    public static void main(String[] args) {
        int máx = 0;
        int min = 0;
        Scanner input = new Scanner(System.in);
        System.out.println("Dime el valor de A");
        int a = input.nextInt();

        System.out.println("Dime el valor de B");
        int b = input.nextInt();

        if (a > b) {
            máx = a;
            min = b;
        }
        else{
            máx = b;
            min = a;
        }
        printArray(creaArray(máx, min));
    }

    public static int[] creaArray(int máx, int min) {
        int[] array = new int[máx - min + 1];
        for (int i = 0; i < array.length; i++) {
            array[i] = min + i;
        }
        return array;
    }

    public static void printArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.printf("%d : %d\n", i, array[i]);
        }
    }

}
