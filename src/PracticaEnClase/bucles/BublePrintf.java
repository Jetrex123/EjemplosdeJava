package PracticaEnClase.bucles;

public class BublePrintf {
    static void main(String[] args) {
        for (int i = 1; i<=10; i++){
            System.out.printf("Número: %d y Par: %b.%n", i, i%2==0);
        }
    }
}
