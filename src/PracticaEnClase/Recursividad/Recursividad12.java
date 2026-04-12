package PracticaEnClase.Recursividad;

public class Recursividad12 {
    public static void main(String[] args) {
        int[] nums = {4, 8, 2, 7, 5, 1, 9};
        ordenarArrayMin(nums, 0);
    }
    public static void printArray(int[] array) {
        System.out.println("[");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + ", ");
        }
        System.out.println("]\n");
    }

        public static void  ordenarArrayMin(int[] array, int pos){
        printArray(array);
            if(pos < array.length-1){
                int posMin = posiciónMinimoArray(array, pos);
                int temp = array[pos];
                array[pos] = array[posMin];
                array[posMin] = temp;
                ordenarArrayMin(array, pos+1);
            }
    }
    public static int posiciónMinimoArray(int[]array,int pos){
       int minVal = array[pos];
       int posMin = pos;
       for(int i =pos+1;i<array.length;i++){
           if (array[i]<minVal){
               minVal = array[i];
               posMin = i;
           }
       }
       return posMin;
    }
}
