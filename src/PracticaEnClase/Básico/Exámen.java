package PracticaEnClase.Básico;

public class Exámen {
        public static void main(String[] args) {
            int[] m = { 5, 10, 22, 53, 4 };
            boolean end = false;

            while(!end){
                end = true;
                for(int i = 0; i < m.length - 1; i++){
                    if(m[i] < m[i + 1]){
                        int temp = m[i];
                        m[i] = m[i + 1];
                        m[i + 1] = temp;
                        end = false;
                    }
                }
            }

            System.out.printf("%d", m[0]);
        }
    }

