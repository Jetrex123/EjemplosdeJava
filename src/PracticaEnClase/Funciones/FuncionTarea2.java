package PracticaEnClase.Funciones;

import java.util.Scanner;

public class FuncionTarea2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter number: ");
        float F = calcularF(input.nextInt());
        System.out.println(F);
    }
    public static float calcularF(float C){
        float F = 32 + (C * 9/5);
        return F;
    }
}


