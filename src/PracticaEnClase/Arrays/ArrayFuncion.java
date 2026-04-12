package PracticaEnClase.Arrays;

public class ArrayFuncion {
    public static void main(String[] args) {

    int[]numeros = {1,2,3,4,5,6,7};
       imprimirArray(numeros);
    }
    public static void imprimirArray(int[] array){
        for (int i=0;i<array.length; i++) {
            System.out.printf("Casilla %d : %d.%n", i, array[i]);
        }
}
}
