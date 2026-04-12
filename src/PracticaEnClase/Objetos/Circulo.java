package PracticaEnClase.Objetos;

import processing.core.PApplet;

import static processing.core.PApplet.dist;


public class Circulo {
    //Atributos
    Punto2D centro;
    float diametro;

    //Constructor

    public Circulo(Punto2D centro, float diametro) {
        this.centro = centro;
        this.diametro = diametro;


    }

    //Getter and Setter
    public Punto2D getCentro() {return centro;}
    public void setCentro(Punto2D centro) {this.centro = centro;}

    public float getDiametro() {return diametro;}
    public void setDiametro(float diametro) {this.diametro = diametro;}


    public void display(PApplet p5){
        p5.strokeWeight(2);p5.stroke(255,0,0);
        p5.fill(255,0,0,50);
        p5.circle(centro.x,centro.y, diametro);
        centro.display(p5);
    }

    public boolean choque(Circulo otro){
        float radio = this.diametro / 2;
        float radioOtro = otro.diametro / 2;
        float d = dist(centro.x, centro.y, otro.centro.x, otro.centro.y);
        return d <= radio + radioOtro;
    }
}
