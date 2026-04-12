package PracticaEnClase.TareasTrabajos;

public class ProbabilidadMoneda {
    public static void main(String[] args) {
        int tiradas = 1000000;
        int[] contador = new int[2];
        float[] probabilidades = new float[2];
        for (int i = 0; i < tiradas; i++) {
            int caraMoneda = (int) Math.floor(Math.random() * 2);
            if (caraMoneda == 0) {
                contador[0]++;
            } else {
                contador[1]++;
            }
        }
        probabilidades[0] = (float) contador[0] / tiradas *100;
        probabilidades[1] = (float) contador[1] / tiradas *100;
        System.out.println("Resultados despues de " + tiradas + " tiradas:");
        System.out.println("Cara: " + contador[0] + " veces, Probabilidad = " + probabilidades[0] + "%");
        System.out.println("Cruz: " + contador[1] + " veces, Probabilidad = " + probabilidades[1] + "%");
    }
}