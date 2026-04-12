package PracticaEnClase.Objetos;

import processing.core.PApplet;

public class PoligonoIrregular {
    Punto2D[] puntos;

    PoligonoIrregular(Punto2D[] puntos){
        this.puntos = puntos;
    }
public PoligonoIrregular(int n){
        this.puntos = new Punto2D[n];
}

    public void  setuPuntAt(int n, Punto2D p){this.puntos[n] = p;}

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
            p5.stroke(255,0,0 );
            p5.line(this.puntos[i].x,this.puntos[i].y,this.puntos[j].x,this.puntos[j].y);
        }
    }
}
