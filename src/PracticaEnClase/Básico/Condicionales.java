package PracticaEnClase.Básico;

public class Condicionales {
    public static void  main(String[] args){
        int velocidad = 80;
        if (velocidad<=40){
            System.out.println("Velocidad muy baja");
        }
        else if(velocidad <=90){
            System.out.println("Velocidad adecuada.");

        }
        else if (velocidad<=120){
            System.out.println("Controla la velocidad");

        }
        else {
            System.out.println("Exeso de velocidad");
        }
    }
}
