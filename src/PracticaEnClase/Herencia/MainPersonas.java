package PracticaEnClase.Herencia;

public class MainPersonas {
    public static void main(String[] args) {
        Persona1 p = new Persona1("Paco", 33, Persona1.SEXO.HOMBRE);
        p.print();

        Profesor2 pr = new Profesor2("Karina", 44, Persona1.SEXO.MUJER, 8, Profesor2.DEPARTAMENTO.MATEMATICAS);
        pr.printOverride(false);
        pr.printOverride(true);

        Alumno2 a = new Alumno2("Jeremías", 16, Persona1.SEXO.HOMBRE, 1, 'd');
        a.printOverride(false);
        a.printOverride(true);
    }
}
