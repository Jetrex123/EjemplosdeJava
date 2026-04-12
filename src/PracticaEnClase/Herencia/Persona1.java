package PracticaEnClase.Herencia;

public class Persona1 {
    //Tipos ennumerados(definición)
    enum SEXO {HOMBRE, MUJER, OTRO};

    //Atributos
    String nom;
    int edad;
    SEXO sexo;


    //Constructor
    public Persona1(String nom, int edad, SEXO sexo){
        this.nom = nom;
        this.edad = edad;
        this.sexo = sexo;
    }
    //Setters

    public void setNom(String nom) {this.nom = nom;}

    public void setEdad(int edad) {this.edad = edad;}

    public void setSexo(SEXO sexo) {this.sexo = sexo;}

    //Getters


    public String getNom() {return nom;}

    public int getEdad() {return edad;}

    public SEXO getSexo() {return sexo;}

    //Otros
    public void print(){
        System.out.printf("%s tiene %d años y es %s.\n",nom, edad, sexo);
    }

}
