package PracticaEnClase.Objetos;

public class Cuadrado2 extends PoligonoIrregular{
    Cuadrado2(){
        super(4);
    }
    Cuadrado2(Punto2D[] puntos) {
        super(puntos);
    }
    public void print(){
        System.out.println("Cuadrado formado por: ");
        for(int i= 0; i<puntos.length; i++){
            this.puntos[i].print();
        }
    }
}