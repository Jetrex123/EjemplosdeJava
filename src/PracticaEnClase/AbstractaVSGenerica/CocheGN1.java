package PracticaEnClase.AbstractaVSGenerica;

public class CocheGN1 {

    String matricula;
    int numPuertas;

    CocheGN1(String matricula){
        this.matricula = matricula;
        this.numPuertas = 5;
    }

    CocheGN1(String matricula, int numPuertas){
        this.matricula = matricula;
        this.numPuertas = numPuertas;
    }

    public String toString(){
        return "Coche: "+matricula+"("+numPuertas+").";
    }
}
