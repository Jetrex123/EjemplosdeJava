package PracticaEnClase.Funciones;

public class Funciontarea5 {
    public static void encontrarMaximo(int[] numeros) {
        int maximo = numeros[0];
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > maximo){
                maximo = numeros[i];
            }
        }
        System.out.printf("El número máximo del array es: %d", maximo);
    }

    public static void main(String[] a) {
       int[] miArray = {1,-3,5,-5,-8,7,9,20};
       encontrarMaximo(miArray);
    }
}
