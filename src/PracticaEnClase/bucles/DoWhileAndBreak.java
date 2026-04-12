package PracticaEnClase.bucles;

import java.util.Scanner;

public class DoWhileAndBreak {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        float suma = 0;
        do {
            System.out.println("Número");
            float n = input.nextFloat();
            if (n == 0) {
                break;
            }
            suma += n;
        } while (true);
        System.out.println("La suma es " + suma);
    }
}

