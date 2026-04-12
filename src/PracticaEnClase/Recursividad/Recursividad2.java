package PracticaEnClase.Recursividad;

public class Recursividad2 {
    public static void main(String[] args) {
   cuentaregresiva(5);
    }
    public static void cuentaregresiva(int n){
        if (n==0){
            System.out.print("BOOOOOOOOOMMMM");
        }
        else {
            System.out.print(n+", ");
            cuentaregresiva(n-1);
        }
    }
}
