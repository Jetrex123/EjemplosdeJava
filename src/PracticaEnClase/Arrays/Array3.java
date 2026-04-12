package PracticaEnClase.Arrays;

public class Array3 {
    public static void main(String[] args) {
        int[]numeros = {1,2 ,3,4,5,6,7};
        float total = sumaArray(numeros);
        System.out.println(total);
    }

    public static float sumaArray(int[] array) {
        int m = 0;
        for (int i = 0; i < array.length; i++) {
        if (array[i]%2==0){
            m = m + 1;
        }
        else
            m = m;
    }
        return m;
}
    }