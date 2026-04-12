package PracticaEnClase.Básico;

import java.util.Scanner;

public class PorteroDiscoteca {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("¿Cuantos años tienes?");
        int Edad = input.nextInt();
        if (Edad >= 18){
            System.out.println("Puedes pasar a la discoteca, bienvenido");

        }
        else {
            System.out.println("Eres menor de edad, no puedes pasar");
        }
    }
}
