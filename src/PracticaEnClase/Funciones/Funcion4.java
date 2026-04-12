package PracticaEnClase.Funciones;

public class Funcion4 {
    public static void main(String[] args) {
        int x = sumaDosNúmeros(5, 10);
        int z = sumaDosNúmeros(x, 10);
        System.out.println(z);
    }

    static int sumaDosNúmeros (int a, int b){
        int suma = a + b;
        return suma;
    }
}
