package PracticaEnClase.Básico;

import java.util.Scanner;

public class DeºCaºF {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter A: ");
        int Fº = input.nextInt();
        Float Cº = (Fº - 32) * (5F / 9) ;
        System.out.println("THE TEMPERATURE OF " + Fº  + " IS " + Cº);

    }
}
