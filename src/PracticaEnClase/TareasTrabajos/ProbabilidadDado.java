package PracticaEnClase.TareasTrabajos;

public class ProbabilidadDado {
    public static void main(String[] args) {
        int[] experiments = {100, 1000, 1_000_000};
        float[][] probabilitats = new float[3][6];
        for (int i = 0; i < experiments.length; i++) {
            int tirades = experiments[i];
            int[] comptador = new int[6];
            for (int t = 0; t < tirades; t++) {
                int caraAleatoria = 1 + (int) Math.floor(Math.random() * 6);
                comptador[caraAleatoria - 1]++;
            }
            for (int cara = 0; cara < 6; cara++) {
                probabilitats[i][cara] = (float) comptador[cara] / tirades * 100;
            }
        }
        System.out.println("Probabilitats observades per a cada experiment:");
        for (int i = 0; i < probabilitats.length; i++) {
            System.out.println("\nExperiment " + (i + 1) + " (" + experiments[i] + " tirades):");
            for (int cara = 0; cara < 6; cara++) {
                System.out.printf("Cara %d: %.6f%%%n", cara + 1, probabilitats[i][cara]);
            }
        }
    }
}

