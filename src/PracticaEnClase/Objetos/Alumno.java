package PracticaEnClase.Objetos;

public class Alumno {

    //1) Atributos o propiedades (variables)
    String nombre;
    int curso;
    char grupo;

    //2) Metodo(s) Constructor (s)
    Alumno(String nombre, int curso, char grupo){
        this.nombre = nombre;
        this.curso = curso;
        this.grupo = grupo;
    }

    Alumno(String nombre){
        this.nombre= nombre;
        this.curso= 1;
        this.grupo= 'A';
    }

    //3) Metodos Getters (accesores)
    public String getNombre(){return this.nombre;}
    public int getCurso(){return this.curso;}
    public char getGrupo(){return this.grupo;}

    //4) Metodos Setters (mutadores)
    public void  setNombre(String nombre){this.nombre= nombre;}
    public void  setCurso(int curso){this.curso= curso;}
    public void  setGrupo(char grupo){this.grupo= grupo;}

    //5) Otros metodos

    public void print(){
        System.out.printf("%s va a %d - $c.\n", nombre, curso, grupo);
    }

}
