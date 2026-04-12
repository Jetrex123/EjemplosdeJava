package PracticaEnClase.Funciones;

public class Funcion6 {
    public static void main(String[] args) {
        float p1 = añadirIVA(5.75f,21);
        float p2 = añadirIVA(100f, 4);
        System.out.println(p1 + " , " + p2);
    }
    public static float añadirIVA(float precio,float IVA){
    float pvp = precio * (1 + IVA / 100);
    return pvp;
}
    }
