package PracticaEnClase.Básico;

import java.util.Scanner;

public class MínimoDosNúmeros {
    public static void main(String[] args){
        int min = 0;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter A: ");
        int a = input.nextInt();
        System.out.println("Enter B: ");
        int b = input.nextInt();
        min = (a>b)? b : a;
        System.out.println("El minimo de "+ a + " y " + b + " es " + min);

    }
}
