package PracticaEnClase.Objetos;

import processing.core.PApplet;

public class TestProcessing extends PApplet {

    Punto2D p1, p2, p3;
    Linea2D l1, l2, l3;

    public static void main(String[] args) {
        PApplet.main("PracticaEnClase.PracticaEnClase.Recursividad.Objetos.TestProcessing");
    }

    public void settings(){
        size(800,800);
        smooth(10);
    }

    public void setup(){
        p1 = new Punto2D('A', 200, 100);
        p2 = new Punto2D('B', 400, 300);
        p3 = new Punto2D('C', 100, 400);

        l1 = new Linea2D(p1, p2);
        l2 = new Linea2D(p2, p3);
        l3 = new Linea2D(p3, p1);
    }

    public void draw(){
        background(255);

        l1.display(this);
        l2.display(this);
        l3.display(this);
    }

}
