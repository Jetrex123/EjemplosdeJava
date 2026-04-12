package PracticaEnClase.Recursividad;

public class RecursividadTarea {
    public static void main(String[] args) {
        System.out.print(division(50,5));
    }
    public static int division(int numero, int divisor) {
        if (numero < divisor) {
            return 0;
        } else {
            return 1 + division(numero - divisor, divisor);
        }
    }
}
