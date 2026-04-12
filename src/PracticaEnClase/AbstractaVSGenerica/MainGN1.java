package PracticaEnClase.AbstractaVSGenerica;

public class MainGN1 {

    public static void main(String[] args) {
        CocheGN1 c1 = new CocheGN1("25782CL", 5);
        CocheGN1 c2 = new CocheGN1("12345HJ", 5);
        CocheGN1 c3 = new CocheGN1("97526Ax", 5);

        Generica1 p = new Generica1(5);

        p.print();

        p.entrada(c1);
        p.entrada(c2);

        p.print();

        p.salida(c1);
        p.entrada(c3);

        p.print();
    }
}
