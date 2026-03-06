package Funciones;

import java.util.Scanner;

public class FuncionTarea7 {
    public static void diferenciaMaxMin(int[] numeros) {
        int maximo = numeros[0];
        int minimo = numeros[0];
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > maximo) {
                maximo = numeros[i];
            }
            if (numeros[i] < minimo) {
                minimo = numeros[i];
            }
        }
        int diferencia = maximo - minimo;
        System.out.println("Número máximo: " + maximo);
        System.out.println("Número mínimo: " + minimo);
        System.out.println("Diferencia entre máximo y mínimo: " + diferencia);
    }
    public static void main(String[] args) {
        int[] miArray = {5, -3, 12, 7, 0, 8};
        diferenciaMaxMin(miArray);
    }
}