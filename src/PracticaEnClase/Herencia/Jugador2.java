package PracticaEnClase.Herencia;

public class Jugador2 extends Persona1 {
    //Atributos
    String NombreEquipo;
    int Goles;
    int Posición;

    //Constructor
    public Jugador2(String nom, int edad, SEXO sexo, String NombreEquipo, int Goles, int Posición){
        super(nom, edad, sexo);
        this.NombreEquipo = NombreEquipo;
        this.Goles = Goles;
        this.Posición = Posición;
    }

    //Getters and Setters

    public String getNombreEquipo() {return NombreEquipo;}
    public void setNombreEquipo(String nombreEquipo) {NombreEquipo = nombreEquipo;}

    public int getGoles() {return Goles;}
    public void setGoles(int goles) {Goles = goles;}

    public int getPosición() {return Posición;}
    public void setPosición(int posición) {Posición = posición;}

    //Otros
    public void print(){
        System.out.printf("El Jugador %s de genero %s tiene %d años y juega en el equipo a %s en la posición %d y metió %d goles.\n", nom, sexo, edad, NombreEquipo, Posición, Goles);
    }
    public void printOverride(boolean b){
        if (b){
            this.print();
        }
        else{
            super.print();
        }
    }
}
