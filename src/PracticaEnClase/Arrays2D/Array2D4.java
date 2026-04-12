package PracticaEnClase.Arrays2D;

public class Array2D4 {
    public static void main(String[] args) {

        int[][] nums={
                {4,9,7,1},
                {3,2,5,4},
                {0,1,8,3},
                {7,6,9,1},
    };
       int[][] p = productoescalado(3, nums);
        }
    public static int [][] productoescalado(int k, int[][]a){
      int[][] p = new int[a.length][a[0].length];
        for (int i=0; i<a.length;i++){
            for (int j=0; j<a[0].length; j++){
                p[i][j] = k * a[i][j];
            }
    }
        return p;
 }
}
