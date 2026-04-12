package PracticaEnClase.Básico;

import java.util.Scanner;

public class Notas {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Que nota has sacado en el exámen?");
        int nota = input.nextInt();
        switch (nota){
            case 0:
            case 1:
            case 2:
            case 3:
            case 4: System.out.println("Suspendido");break;
            case 5: System.out.println("Aprobado justo");break;
            case 6: System.out.println("Regular");break;
            case 7: System.out.println("Bien");break;
            case 8: System.out.println("Muy bien");break;
            case 9: System.out.println("Genio");break;
            case 10: System.out.println("Exelente");break;
            default:System.out.println("Esta nota no es posible");
        }
    }
}
