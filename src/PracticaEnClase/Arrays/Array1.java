package PracticaEnClase.Arrays;

public class Array1 {
    public static void main(String[] args) {
        int[]numeros = {1,2,3,4,5,6,7};
        System.out.printf("%d",numeros[2]);
        int x = numeros.length;
        for (int i=0;i<numeros.length; i++) {
            System.out.printf("Casilla %d : %d.%n", i, numeros[i]);
        }
            for (int i= numeros.length;i>0; i++) {
                System.out.printf("Casilla %d : %d.%n", i, numeros[i]);
            }
    }

}