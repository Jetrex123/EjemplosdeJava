package PracticaEnClase.Recursividad;

public class Recursividad4 {
    public static void main(String[] args) {
System.out.print(be(5,3));
    }

    public static int be(int b, int e) {
        if (e == 0) {
            return 1;
        } else {
            return b * be(b, e - 1);
        }
    }
}
