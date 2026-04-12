package PracticaEnClase.Funciones;

import java.util.Scanner;

public class FuncionTarea3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter number: ");
        int n = input.nextInt();
        int N = n;
        System.out.printf("Las multiplicaciones de %d son %d", n,factorial(N));
    }
    public static int factorial(int N){
       for (int i=0;i<=10;i++){
            N = i * N;
        }
        return N;
    }
}




