package PracticaEnClase.Funciones;

public class Funcion17 {
    public static void main(String[] args) {
        int[] a = {3, 6, 8, 9, 2};
        int [] b = {2, 4, 6, 8, 10};
        int[] c = creaArray(a, b);
        printArray(c);
    }

    public static int[] creaArray(int[] a, int[] b) {
        int[] c = new int[a.length + b.length ];
        for (int i = 0; i < c.length; i++) {
            if (i % 2 == 0) {
                c[i] = a[i*2];
            }
            else {
                c[i] = b[i/2-1];
            }
        }
        return c;
    }

    public static void printArray(int[] c) {
        for (int i = 0; i < c.length; i++) {
            System.out.printf("%d : %d\n", i, c[i]);
        }
    }
}
