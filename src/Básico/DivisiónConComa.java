package Básico;

import java.util.Scanner;

public class DivisiónConComa {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter A: ");
        float a = input.nextFloat();
        System.out.println("Enter B: ");
        float b = input.nextFloat();
        float sum = a / b;
        System.out.println("THE Básico.División OF "+ a + " AND " + b + " IS " + sum);

    }
}
