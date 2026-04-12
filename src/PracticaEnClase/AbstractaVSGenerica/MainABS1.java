package PracticaEnClase.AbstractaVSGenerica;

public class MainABS1 {
    public static void main(String[] args) {
        //no se pueden crear instancias de clases abstractas.
        //ABS1 c = new ABS1(10);
        //c.print();


        //si que podemos crear objetos de subclase de la clase abstracta
        SubABS1 sb = new SubABS1(10, 20);
        sb.print();
    }
}
