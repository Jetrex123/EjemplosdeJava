package PracticaEnClase.Funciones;

public class Funciontarea4 {
    public static void contarPositivos(int[] numeros) {
        int contador = 0;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i]>=0){
                contador++;
            }
        }
        System.out.printf("La cantidad de números positivos en esta Array es de: %d", contador);
    }

    public static void main(String[] a) {
       int[] miArray = {1,-3,5,-5,-8,7,9,20};
       contarPositivos(miArray);
    }
}
