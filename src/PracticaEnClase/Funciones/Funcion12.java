package PracticaEnClase.Funciones;

public class Funcion12 {
    public static void main(String[] args) {
        int[] a = {4, 2, 7, 5, 9, 0, 1, 3};

        printArray(subArray(a,  3,  5));
    }

    public static int[] subArray(int[] original, int a, int b) {
        int[] array = new int[b - a + 1];
        for (int i = 0; i < array.length; i++) {
            array[i] = original[a + i];
        }
        return array;
    }

    public static void printArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.printf("%d : %d\n", i, array[i]);
        }
    }

}
