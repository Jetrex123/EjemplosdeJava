package PracticaEnClase.Básico;

import java.util.Scanner;

public class MediaNúmeros {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter A: ");
        int a = input.nextInt();
        System.out.println("Enter B: ");
        int b = input.nextInt();
        System.out.println("Enter C: ");
        int c = input.nextInt();
        Float media = (a + b + c) / 3f;

        System.out.println("THE AVERAGE OF"+ a + "," + b + " AND " + c + " IS " + media);

    }
}
