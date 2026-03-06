package Casting;


import org.stringtemplate.v4.ST;

public class EjemploCasting {

    public static void main(String[] args) {
        Persona1 persona = new Persona1("Paco");
        Alumno2 alumno = new Alumno2("Bel", 4);
        Profesor2 profesor = new Profesor2("Pep", "MATEMATICAS");

        // no es posible copiar objetos aentre subclases
        // alumno = profesor;
        // profesor = alumno;

        // copiar desde subclase  superclase
        persona = alumno;

        //casting ascendente ( convertir un objeto de la subclase en un objeto de la superclase)
        Alumno2 alumno2 = (Alumno2) persona;
    }

    static class Persona1 {
        String nom;

        Persona1(String nom) {
            this.nom = nom;
        }
    }

    static class Alumno2 extends Persona1 {
        int curs;

        Alumno2(String nom, int curs) {
            super(nom);
            this.curs = curs;
        }
    }
        static class Profesor2 extends Persona1{
            String departamento;
            Profesor2(String nom, String departamento){super(nom);this.departamento = departamento;}

        }
    }
