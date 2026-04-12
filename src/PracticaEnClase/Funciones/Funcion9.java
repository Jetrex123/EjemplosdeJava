package PracticaEnClase.Funciones;

import java.util.Scanner;

public class Funcion9 {
    public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            System.out.println("Enter number: ");
            int n = input.nextInt();
            System.out.printf("El valor absoluto de %d es %d", n, absolut(n));
    }
    public static int absolut(int n){
        return (n>=0) ? n : -n;
    }
}
