package PracticaEnClase.Recursividad;

public class RecursividadIndirecta1 {
    public static void main(String[] args) {
boolean p = par(5);
    }

    public static boolean par(int n) {
        if (n == 0) {
            return true;
        } else{
            return impar(n-1);
        }
    }
    public static boolean impar(int n) {
        if (n == 0) {
            return false;
        } else{
            return par(n-1);
        }
    }
}