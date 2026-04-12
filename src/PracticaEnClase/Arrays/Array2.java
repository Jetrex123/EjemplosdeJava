package PracticaEnClase.Arrays;

public class Array2 {
    public static void main(String[] args) {
        int[]numeros = {1,2,3,4,5,6,7};
        float total = sumaArray(numeros);
        System.out.println(total);
    }

    public static float sumaArray(int[] array) {
        int x = 0;
        int m = 0;
        for (int i = 0; i < array.length; i++) {
        if (array[i]%2==0){
            x = x + array[i];
            m = m + 1;
        }
        else
            x = x;
    }
        return x / m;
}
    }