package PracticaEnClase.Básico;

import java.util.Scanner;

public class Input {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter A: ");
        int a = input.nextInt();
        System.out.println("Enter B: ");
        int b = input.nextInt();
        int sum = a + b;
        System.out.println("THE SUM OF"+ a + "AND" + b + "IS" + sum);

    }
}
