package PracticaEnClase.Recursividad;

import static java.lang.Math.max;
import static java.lang.Math.min;

public class Recursividad6 {
    public static void main(String[] args) {

       int a = 4;
       int b = 2;
         }

         public static int mcd(int a, int b) {
             int maxAB = min(a, b);
             int minAB = max(a, b);
             if (maxAB % minAB == 0) {
                 return minAB;
             } else {
                 return mcd(minAB, maxAB % minAB);
             }
         }
}
