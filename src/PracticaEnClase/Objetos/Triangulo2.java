package PracticaEnClase.Objetos;

import processing.core.PApplet;

public class Triangulo2 {
    Punto2D[] puntos;

    Triangulo2(Punto2D p1, Punto2D p2, Punto2D p3){
        this.puntos = new Punto2D[3];
        this.puntos[0] = p1;
        this.puntos[1] = p2;
        this.puntos[2] = p3;
    }

    public void setP1(Punto2D p1){this.puntos[0] = p1;}
    public void setP2(Punto2D p2){this.puntos[1] = p2;}
    public void setP3(Punto2D p3){this.puntos[2] = p3;}
    public void  setuPuntAt(int n, Punto2D p){this.puntos[n] = p;}

    public Punto2D getP1(){return this.puntos[0];}
    public Punto2D getP2(){return this.puntos[1];}
    public Punto2D getP3(){return this.puntos[2];}
    public Punto2D getPuntAt(int n){return this.puntos[n];}

    public void print() {
        System.out.println("LINEA: ");
        for(int i=0;i<puntos.length;i++){
            this.puntos[i].print();
        }
    }
    public void display(PApplet p5){
        p5.strokeWeight(3);
        for(int i=0;i<puntos.length;i++){
            this.puntos[i].display(p5);
            int j = (i+1)% puntos.length;
            p5.stroke(255,0,0);
            p5.line(this.puntos[i].x,this.puntos[i].y,this.puntos[j].x,this.puntos[j].y);
        }
    }
}
