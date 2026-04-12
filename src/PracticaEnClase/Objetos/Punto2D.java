package PracticaEnClase.Objetos;

import processing.core.PApplet;

public class Punto2D {
    //1) Atributos o propiedades (variables)
    float x, y;
    char nom;

    //2) Metodo(s) Constructor (s)
    Punto2D(char nom){
        this.nom = nom; this.x= 0; this.y= 0;
    }

    Punto2D(char nom, float x, float y){
        this.nom = nom; this.x= x; this.y= y;
    }

    //3) Metodos Getters (accesores)
    public char getNom(){return this.nom;}
    public float getX(){return this.x;}
    public float getY(){return this.y;}

    //4) Metodos Setters (mutadores)
    public void  setNom(char nom){this.nom= nom;}
    public void  setX(float x){this.x= x;}
    public void  setY(float y){this.y= y;}
    public void  setXY(float x, float y){this.x= x; this.y=y;}

    //5) Otros metodos

    public void print(){
        System.out.printf("Punt %c : (%f, %f).\n", nom, x, y);
    }

    public void display(PApplet p5){
        p5.fill(0); p5.noStroke();
        p5.circle(this.x, this.y,20);
        p5.textSize(14); p5.textAlign(p5.CENTER);
        String info = nom + ":("+x+", "+y+")";
        p5.text(info,this.x,this.y -10);
    }
}
