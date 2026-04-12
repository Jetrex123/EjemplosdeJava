package PracticaEnClase.bucles;

public class ImperesEntre1Y13 {
    static void main(String[] args) {
        int index = 1;
        do {
           if (index %2==0) {
               System.out.println(index);
           }
            index = index + 1;
        } while (index<=13);
    }
}
