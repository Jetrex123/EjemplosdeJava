package PracticaEnClase.Funciones;

import java.util.Scanner;

public class Funcion18 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter email: ");
        String email = input.next();

        System.out.printf("%s es valido? %b.\n", email, emailValido(email));
    }
    public static boolean emailValido(String email){
        int posAt = email.indexOf('@');
        int posAt2 = email.lastIndexOf('@');
        boolean oneAt = (posAt == posAt2);
        int posDot = email.lastIndexOf('.');
        int numChars = email.length();
        int numCharsDomini=numChars-posDot-1;
        if(posAt==-1 || posAt<3 || !oneAt){
            return false;
        }
       else if (posDot==-1 || posDot-posAt<3){
            return false;
        }
       else if (! (numCharsDomini == 2 || numCharsDomini == 3)) {
           return false;
        }
       else {
           return true;
        }
    }
}
