package PracticaEnClase.Arrays2D;

public class Array2D3 {
    public static void main(String[] args) {

        int[][] nums={
                {4,9,7,1},
                {3,2,5,4},
                {0,1,8,3},
                {7,6,9,1},
        };

        printOverDiagonal(nums);
    }
    public static void  printOverDiagonal(int[][] array){
        for(int i=0;i< array.length;i++){
            for(int t= 0; t<i; t++){
                System.out.printf("\t");
            }
            for (int j=i+1;j<array[0].length;j++){
                System.out.printf("%d\t", array[i][j]);
                }
            System.out.println("\n");
            }
        }

        public static int[][] sumaMatrius(int[][] a, int[][] b){
        int [][] s = new int[a.length][a[0].length];
        for (int i=0; i<a.length;i++){
            for (int j=0; j<a[0].length; j++){
                s[i][j] = a[i][j] + b[i][j];
            }
        }
        return s;
        }
    }

