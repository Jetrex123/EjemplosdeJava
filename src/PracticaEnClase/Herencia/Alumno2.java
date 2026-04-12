package PracticaEnClase.Herencia;

public class Alumno2 extends Persona1 {
    //Atributos
    int curso;
    char grupo;

    //Constructor
    public Alumno2(String nom, int edad, Persona1.SEXO sexo, int curso, char grupo){
        super(nom, edad, sexo);
        this.curso = curso;
        this.grupo = grupo;
    }

    //Getters and Setters

    public int curso() {return curso;}
    public void setCurso(int curso) {this.curso = curso;}

    public char grupo() {return grupo;}
    public void setGrupo(char grupo) {this.grupo = grupo;}

    //Otros
    public void print(){
        System.out.printf("El Alumno %s de genero %s tiene %d años y va a %d en el grupo %c.\n", nom, sexo, edad, curso, grupo);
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
