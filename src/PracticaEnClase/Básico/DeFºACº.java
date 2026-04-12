package PracticaEnClase.Básico;

import java.util.Scanner;

public class DeFºACº {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter A: ");
        Float Cº = input.nextFloat();
        Float Fº =  32 + (Cº * 5F / 9) ;
        System.out.println("THE TEMPERATURE OF " + Cº  + " IS " + Fº);

    }
}
