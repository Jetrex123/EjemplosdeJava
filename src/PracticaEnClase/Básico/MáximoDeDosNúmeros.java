package PracticaEnClase.Básico;

import java.util.Scanner;

public class MáximoDeDosNúmeros {
    public static void main(String[] args){
        int máx = 0;
        Scanner input = new Scanner(System.in);
        System.out.println("Dime el valor de A");
        int a = input.nextInt();

        System.out.println("Dime el valor de B");
        int b = input.nextInt();

        if (a > b) {
          máx = a;
        }
        else{
            máx = b;
        }
        System.out.println("El número mas grande es " + a + " y " + b + " es " + máx );
    }
}
