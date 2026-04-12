package PracticaEnClase.Funciones;

public class Funcion13 {
    public static void main(String[] args) {
        int[] a = {3, 6, 8, 9, 2};
       int [] b = {3, 6, 8, 9, 2};
        System.out.printf("%b", sameArrays(a, b));
    }

    public static boolean sameArrays(int[] a, int [] b) {
        if (a.length != b.length){
            return false;
        }
        else {
            for (int i = 0; i < a.length; i++) {
                if (a[i] != b[i]) {
                    return false;
                }
            }
            return true;
        }
    }

    public static void printArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.printf("%d : %d\n", i, array[i]);
        }
    }

}
