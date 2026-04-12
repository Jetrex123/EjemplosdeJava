package PracticaEnClase.AbstractaVSGenerica;

public class BicicletaGN1 {

    String matricula;
    String marca;

    BicicletaGN1(String matricula, String marca){
        this.matricula = matricula;
        this.marca = marca;
    }

    public String toString(){
        return "Bici: " + matricula + "(" + marca + ").";
    }
}
