package PracticaEnClase.Recursividad;

public class Recursividad10Importante {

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
    return Bocata.substring(0,1);
    }
public static boolean esTragable(String Bocata){
        return Bocata.length()==1;
    }
public static void tragar (String Bocata){
    System.out.print(Bocata);
    System.out.println("Ñam!");
    }
public static String llevar(String Bocata, String t){
    return Bocata.replaceFirst(t,"");
    }
}
