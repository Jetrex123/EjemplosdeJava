package PracticaEnClase.ClaseObjeto;

public class EjemploObjeto {
    public static void main(String[] args) {
        Persona1 p1 = new Persona1("Paco");
        System.out.println(p1.hashCode());


        Persona1 p2 = new Persona1("Paco");
        System.out.println(p2.hashCode());

        if(p1 == p2){
            System.out.println("Son iguales");}
        else { System.out.println("Son diferentes");}


        if(p1.equals(p2)){
            System.out.println("Son iguales");}
        else{System.out.println("Son diferentes");}

        System.out.println(p1);
        System.out.println(p2 );
    }

    static class Persona1 {
        String nom;
        Persona1(String n){ this.nom = n;}

        public boolean equals(Object o){
            Persona1 otra = (Persona1) o;
            return nom.equals(otra.nom);
        }
        public String toString(){
            return "Persona : " + this.nom + ".";
        }
    }
}
