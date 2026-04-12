package PracticaEnClase.Funciones;

public class FuncionTarea1 {
    public static void main(String[] args) {
        float p1 = perimetro (5,10);
        float p2 = perimetro (50,3);
        System.out.println(p1 + " , " + p2);
    }
    public static float perimetro(int largo,int ancho){
        float calculo = 2 * (largo + ancho);
        return calculo;
    }
}
