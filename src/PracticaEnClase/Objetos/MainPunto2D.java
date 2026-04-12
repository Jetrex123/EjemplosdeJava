package PracticaEnClase.Objetos;

public class MainPunto2D {
    public static void main(String[] args) {

        Punto2D p1, p2; //1) Declaración

        //2) Instanciación / creación con los (s) constructor (s)
        p1 = new Punto2D('O');
        p2 = new Punto2D('A', 200, 100);

        //3) Usar metodos de la clase Alumno
        p1.print();
        p1.setXY(50, 300);
        p1.print();

        p2.setNom('B');
        p2.print();
        System.out.println("Puntos; " + p1.getNom() + ", " + p2.getNom());

        // Error NullPointerException

    }
}