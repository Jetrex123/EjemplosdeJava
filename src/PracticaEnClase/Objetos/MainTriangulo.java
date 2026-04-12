package PracticaEnClase.Objetos;

import processing.core.PApplet;

public class MainTriangulo extends PApplet {
    Triangulo2 t1;
    PoligonoIrregular p1;
    public static void main(String[] args) {
        PApplet.main("PracticaEnClase.PracticaEnClase.Recursividad.Objetos.MainTriangulo");
    }
    public void settings(){
        size(800,800);
    }
    public void setup(){
        t1 = new Triangulo2(new Punto2D('a', 400,100),
                            new Punto2D('b', 500,300),
                            new Punto2D('b', 300,300));
        p1 = new PoligonoIrregular(3);
        p1.setuPuntAt(0, new Punto2D('1', 200, 200));
        p1.setuPuntAt(1, new Punto2D('2', 250, 400));
        p1.setuPuntAt(2, new Punto2D('3', 100, 500));
    }
    public void draw(){
        background(255);
        t1.display(this);
        p1.display(this);
    }
}
