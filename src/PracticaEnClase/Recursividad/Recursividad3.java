package PracticaEnClase.Recursividad;
public class Recursividad3 {
    public static void main(String[] args) {
     System.out.print(fibo(5));
    }
    public static int fibo(int n){
        if (n==0 || n==1){
            return 1;
        }
        else {
            return fibo(n-1) + fibo(n-2);
        }
    }
}
