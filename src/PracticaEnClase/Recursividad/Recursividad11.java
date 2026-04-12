package PracticaEnClase.Recursividad;

public class Recursividad11 {
    public static void main(String[] args) {

        String Bocata  = "Bocatademortadela";
        ComerBocata(Bocata);
    }
public static void ComerBocata(String Bocata) {
    if (esTragable(Bocata)) {
        tragar(Bocata);
    } else {
        String bocí = morder(Bocata);
        ComerBocata(bocí);
        ComerBocata(llevar(Bocata, bocí));
    }
}
public static String morder(String Bocata){
    int mida = 1 + (int) (Math.random()*4);
    return Bocata.substring(0,mida);
    }
public static boolean esTragable(String Bocata){
        return Bocata.length()<=4;
    }
public static void tragar (String Bocata){
    System.out.print(Bocata);
    System.out.println("Ñam!");
    }
public static String llevar(String Bocata, String t){
    return Bocata.replaceFirst(t,"");
    }
}
