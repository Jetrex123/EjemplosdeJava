package PracticaEnClase.Arrays2D;

public class Array2D2 {
    public static void main(String[] args) {

        String[][] array = {
                {"A", "B", "C", "D"},
                {"E", "F", "G", "H"},
        };

        System.out.println("LENGTH:" + array[0].length);

            for (int j=0;j< array[0].length;j++){
                for (int i=0; i<array.length;i++){
System.out.printf("%d, %d : %s.\n", i, j, array[i][j]);
            }
        }
    }
}
