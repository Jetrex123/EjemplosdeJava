package PracticaEnClase.Funciones;

public class Funcion7 {
    public static void main(String[] args) {
        float C = calcularC(40);
        System.out.println(C);
    }
    public static float calcularC(float F){
        float C = (F - 32) * (5/9);
        return C;
}
    }