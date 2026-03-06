package Básico;

import java.util.Scanner;


public class F {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter A: ");
        int a = input.nextInt();
        System.out.println("Enter B: ");
        int b = input.nextInt();
        float F= a * b;
        System.out.println("THE Básico.F OF"+ a +  " IS " + F);

    }
}
