package PracticaEnClase.Básico;

public class Condicionales2 {
    public static enum Dias_Semana {L,Ma,Mi,J,V,S,D};
    public static void main(String[] args) {
        Dias_Semana a = Dias_Semana.L;
        switch (a){
            case L : case Ma: case Mi: case J: case V:
                System.out.println("Día Laborable");
                break;
            case S: case D:
                System.out.println("Fin De Semana");

        }

    }
}
