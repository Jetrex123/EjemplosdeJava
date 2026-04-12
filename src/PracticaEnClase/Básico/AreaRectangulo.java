package PracticaEnClase.Básico;

import java.util.Scanner;

public class AreaRectangulo {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter A: ");
        int a = input.nextInt();
        System.out.println("Enter B: ");
        int b = input.nextInt();
        int sum = a * b;
        System.out.println("THE AREA OF "+ a + " AND " + b + " IS " + sum);

    }
}
