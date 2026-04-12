package PracticaEnClase.Objetos;

public class MainAlumnoYProfesor {

    public static void main(String[] args) {

        Alumno a1, a2, a3; //1) Declaración
        a3 = null;

        //2) Instanciación / creación con los (s) constructor (s)
        a1 = new Alumno("Paco", 3, 'F');
        a2 = new Alumno("Pep");

        //3) Usar metodos de la clase Alumno
        a1.print();
        a1.setNombre("Paquito");
        a1.setGrupo('C');
        a1.print();

        System.out.println("Alumnos; " + a1.getNombre()+ ", "+ a2.getNombre());

        // Error NullPointerException
        a3.print();

    Profesor p1, p2; //1) Declaración

    //2) Instanciación / creación con los (s) constructor (s)
    p1 = new Profesor("Joan", 35, "Física");
    p2 = new Profesor("María");

    //3) Usar metodos de la clase Alumno
        p1.print();
        p1.setNombre("Paquito");
        p1.setEdad(45);
        p1.print();

        System.out.println("Alumnos; " + p1.getNombre()+ ", "+ p2.getNombre());


}

}
