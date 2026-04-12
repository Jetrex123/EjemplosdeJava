package PracticaEnClase.Arrays2D;

public class Array2D5 {
    public static void main(String[] args) {
        int[][] nums = {
                {4, 9, 7, 1},
                {3, 2, 5, 4},
                {0, 1, 8, 3},
                {7, 6, 9, 1},
        };
        int[][] nums2 = {
                {4, 9, 7, 1},
                {3, 2, 5, 4},
                {0, 1, 8, 3},
                {7, 6, 9, 1},
        };
        boolean b = iguales(nums, nums2);
        System.out.printf("son iguales las matrius? %b.", b);
    }

    public static boolean iguales(int[][] a, int[][] b) {
        if (a.length != b.length || a[0].length != b[0].length) {
            return false;
        }
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                if (a[i][j] != b[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }
}