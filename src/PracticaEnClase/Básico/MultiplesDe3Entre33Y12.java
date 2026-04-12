package PracticaEnClase.Básico;

public class MultiplesDe3Entre33Y12 {
    static void main(String[] args) {
        int index = 33;
        do {
            if (index %3==0) {
                System.out.println(index);
            }
            index = index - 1;
        } while (index>=12);
    }
}
