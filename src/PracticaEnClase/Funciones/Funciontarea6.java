package PracticaEnClase.Funciones;

public class Funciontarea6 {
    public static void encontrarMinimo(int[] numeros) {
        int minimo = numeros[0];
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] < minimo){
                minimo = numeros[i];
            }
        }
        System.out.printf("El número mínimo del array es: %d", minimo);
    }

    public static void main(String[] a) {
       int[] miArray = {1,-3,5,-5,-8,7,9,20};
       encontrarMinimo(miArray);
    }
}
