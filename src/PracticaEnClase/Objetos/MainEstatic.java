package PracticaEnClase.Objetos;

public class MainEstatic {
    public static void main(String[] args) {


        Estatic e = new Estatic("Cosa 1");
        String nom = e.nom;
        e.print();

        String nomE = Estatic.nomEstatic;
        Estatic.printEstatic();

        Estatic e2 = new Estatic("Cosa 2");
        Estatic e3 = new Estatic("Cosa 3");

        System.out.println(Estatic.nomEstatic);
        System.out.println(Estatic.numEstatics);
    }
}
