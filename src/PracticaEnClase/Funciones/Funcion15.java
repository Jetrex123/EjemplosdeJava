package PracticaEnClase.Funciones;

public class Funcion15 {
    public static void main(String[] args) {
        int[] a = {3, 6, 8, 9, 2};
       int [] b = {2, 4, 6, 8, 10};
        int[] c = sumaArray(a, b);
        printArray(c);
    }

    public static int[] sumaArray(int[] a, int[] b) {
        int[] c = new int[a.length + b.length];
        for (int i = 0; i < a.length; i++) {
            c[i] = a[i];
        }
        for (int i = 0; i < a.length; i++) {
            c[i + a.length] = b[i];
        }
        return c;
    }

    public static void printArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.printf("%d : %d\n", i, array[i]);
        }
    }

}
