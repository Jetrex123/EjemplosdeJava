package PracticaEnClase.Básico;

import java.util.Scanner;

import static java.lang.Math.PI;

public class Areacirculo {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter A: ");
        int a = input.nextInt();
        Double área = a *a * PI;
        System.out.println("THE ÁREA OF " + a  + " IS " + área);

    }
}
