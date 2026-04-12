package PracticaEnClase.Funciones;

public class Funcion5 {
    public static void main(String[] args) {
        float p1 = añadirIVA(5.75f);
        float p2 = añadirIVA(100f);
    }
    public static float añadirIVA(float precio){
    float pvp = precio * 1.21f;
    return pvp;
}
    }
