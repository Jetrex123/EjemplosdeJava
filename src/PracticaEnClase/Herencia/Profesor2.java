package PracticaEnClase.Herencia;

public class Profesor2 extends Persona1 {
    enum DEPARTAMENTO{FISICA, CATALAN, INGLES, MATEMATICAS, CASTELLANO};
    //Atributos
    int añosDocente;
    DEPARTAMENTO departamento;

    //Constructor
    public Profesor2(String nom, int edad, SEXO sexo, int añosDocente, DEPARTAMENTO departamento){
        super(nom, edad, sexo);
        this.añosDocente = añosDocente;
        this.departamento = departamento;
    }

    //Getters and Setters

    public int getAñosDocente() {return añosDocente;}
    public void setAñosDocente(int añosDocente) {this.añosDocente = añosDocente;}

    public DEPARTAMENTO getDepartamento() {return departamento;}
    public void setDepartamento(DEPARTAMENTO departamento) {this.departamento = departamento;}

    //Otros
    public void print(){
        System.out.printf("El profesor %s de genero %s tiene %d años de los cuales lleva %d trabajando en el departamento de %s.\n", nom, sexo, edad, añosDocente, departamento);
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
