package PracticaEnClase.Casting;

public class ArraySuperClase {
    public static void main(String[] args) {
        Persona1[] personas = new Persona1[3];
        personas[0] = new Alumno2("Pep", 4);
        personas[1] = new Profesor2("Jaume", "Mates");
        personas[2] = new Alumno2("Bel", 3);

       for( int i= 0; i<personas.length; i++){
            personas[i].print();}
        int a = 0, p = 0;
        for( int i= 0; i<personas.length; i++) {
            if (personas[i] instanceof Alumno2){
                a++;
                personas[i].print();
            }
            else {
                p++;
            }
        }
        System.out.print( a + " Alumnos " + "y " + p + " Peronas" + "\n");
    }

    static class Persona1 {
        String nom;
        Persona1(String nom) {this.nom = nom;}
        void print(){ System.out.print("Persona: " + this.nom + "\n");}
    }

    static class Alumno2 extends Persona1 {
        int curs;Alumno2(String nom, int curs) {super(nom);this.curs = curs;}
        void print(){ System.out.print("Persona: " + this.nom + ", "+ this.curs  + "\n");}
    }
    static class Profesor2 extends Persona1 {
        String departamento;
        Profesor2(String nom, String departamento){super(nom);this.departamento = departamento;}
        void print(){ System.out.print("Persona: " + this.nom + ", " + this. departamento + "\n");}
    }
}
