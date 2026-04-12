package PracticaEnClase.Objetos;

import processing.core.PApplet;

public class Triangulo {
    Punto2D p1, p2, p3;

    Triangulo(Punto2D p1, Punto2D p2, Punto2D p3){
        this.p1 = p1; this.p2 = p2; this.p3 = p3;
    }

    public void setP1(Punto2D p1){this.p1 = p1;}
    public void setP2(Punto2D p2){this.p2 = p2;}
    public void setP3(Punto2D p3){this.p3 = p3;}

    public Punto2D getP1(){return this.p1;}
    public Punto2D getP2(){return this.p2;}
    public Punto2D getP3(){return this.p3;}

    public void print() {
        System.out.println("LINEA: ");
        p1.print();
        p2.print();
        p3.print();

    }
    public void display(PApplet p5){
        p1.display(p5);
        p2.display(p5);
        p3.display(p5);
        p5.stroke(255,0,0);
        p5.line(p1.x, p1.y, p2.x, p2.y);
        p5.line(p2.x, p2.y, p3.x, p3.y);
        p5.line(p3.x, p3.y, p1.x, p1.y);
    }
}
