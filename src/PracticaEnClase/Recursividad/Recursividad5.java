package PracticaEnClase.Recursividad;

public class  Recursividad5 {
    public static void main(String[] args) {
System.out.print(be(5,3));
    }

    public static int be(int b, int e) {
        if (e == 0) {
            return 1;
        } else if (e%2==0){
            return be(b,e/2)*be(b, e/2);
            }else
            return be(b,0)*be(b, e/2)*be(b, e/2);
        }
    }

