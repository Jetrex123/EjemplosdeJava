package PracticaEnClase.Recursividad;

public class Recursividad9 {
    public static void main(String[] args) {
        System.out.print(Capicua("lamal"));
    }
    public static boolean Capicua(String a) {
        if (a.length() == 1) {
            return true;
        } else {
           return a.charAt(0) == a.charAt(a.length() - 1) &&
            Capicua(a.substring(1,a.length()-1));
        }
    }
    }

