package PracticaEnClase.Recursividad;

public class Recursividad8 {
    public static void main(String[] args) {
        String s = "Messi";
    }
    public static String Revés(String s){
        if (s.length()==1){
            return s;
        } else{
            char cFirst=s.charAt(0);
            String s2=s.substring(1,s.length());
            return Revés (s2) + cFirst;
        }
    }
}
