package PracticaEnClase.Funciones;

import java.util.Scanner;

public class Funcion8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter number: ");
        int n = input.nextInt();
        System.out.printf("El factorial de %d es %d", n,factorial(n));
    }

    public static int factorial(int n){
        int f = 1;
        while (n>1){
            f = f * n;
            n = n - 1;
        }
        return f;
    }
}

