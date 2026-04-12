package PracticaEnClase.Objetos;

public class Profesor {
    //1) Atributos o propiedades (variables)
    String nombre;
    int edad;
    String departamento;

    //2) Metodo(s) Constructor (s)
    Profesor(String nombre, int edad, String departamento){
        this.nombre = nombre;
        this.edad = edad;
        this.departamento = departamento;
    }

    Profesor(String nombre){
        this.nombre= nombre;
        this.edad= 30;
        this.departamento= "Quinto";
    }

    //3) Metodos Getters (accesores)
    public String getNombre(){return this.nombre;}
    public int getEdad(){return this.edad;}
    public String getDepartamento(){return this.departamento;}

    //4) Metodos Setters (mutadores)
    public void  setNombre(String nombre){this.nombre= nombre;}
    public void  setEdad(int edad){this.edad= edad;}
    public void  setDepartamento(String departamento){this.departamento= departamento;}

    //5) Otros metodos

    public void print(){
        System.out.printf("%s tiene %d años y vive en $c.\n", nombre, edad, departamento);
    }
}
