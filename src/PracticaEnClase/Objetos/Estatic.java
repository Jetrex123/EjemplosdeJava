package PracticaEnClase.Objetos;

public class Estatic {

    String nom; //propiedad - atributo de la clase (no estatica)

    static String nomEstatic; //propiedad - atributo de la clase (si estatica)

    static int numEstatics = 0;

    public Estatic(String n){
        this.nom = n;
        Estatic.nomEstatic = n;
        Estatic.numEstatics++;
    }

    public String getNom(){return this.nom;}

    public void print(){System.out.println(this.nom);}

    public static void printEstatic(){
        System.out.println("ESTATIC");
    }
}
