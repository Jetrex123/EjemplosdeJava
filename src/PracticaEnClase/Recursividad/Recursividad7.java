package PracticaEnClase.Recursividad;

public class Recursividad7 {
    public static void main(String[] args) {
        int numero = 5;
        int multiplicacion = 8;
    }

    public static int hecho(int numero, int multiplicacion) {
        if (multiplicacion == 0) {
            return 0;
        } else {
            return hecho(numero, multiplicacion - 1) + numero;
        }
    }
}
