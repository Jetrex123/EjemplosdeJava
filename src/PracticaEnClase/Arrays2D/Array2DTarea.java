package PracticaEnClase.Arrays2D;

public class Array2DTarea {
    public class OrdenacionRecursiva {

        public static void ordenarRec(int[] arr, int end) {
            if (end <= 0) return;
            int maxIndex = encontrarMax(arr, end);
            int temp = arr[maxIndex];
            arr[maxIndex] = arr[end];
            arr[end] = temp;
            ordenarRec(arr, end - 1);
        }
        public static int encontrarMax(int[] arr, int end) {
            int maxIndex = 0;
            for (int i = 1; i <= end; i++) {
                if (arr[i] > arr[maxIndex]) {
                    maxIndex = i;
                }
            }
            return maxIndex;
        }
        public static void main(String[] args) {
            int[] arr = {5, 2, 9, 1, 7, 3};
            ordenarRec(arr, arr.length - 1);
            for (int n : arr) {
                System.out.print(n + " ");
            }
        }
    }
}
