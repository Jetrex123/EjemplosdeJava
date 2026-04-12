package PracticaEnClase.Funciones;

public class FuncionTarea8 {
    public static void generarPrimos(int N) {
        int[] primos = new int[N];
        int contador = 0;
        int numero = 2;
        while (contador < N) {
            if (esPrimo(numero)) {
                primos[contador] = numero;
                contador++;
            }
            numero++;
        }
        System.out.print("Los " + N + " primeros números primos son: ");
        for (int i = 0; i < N; i++) {
            System.out.print(primos[i] + " ");
        }
        System.out.println();
    }
    public static boolean esPrimo(int num) {
        if (num < 2) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }
    public static void main(String[] args) {
        int N = 10;
        generarPrimos(N);
    }
}
