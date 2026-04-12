package PracticaEnClase.Objetos;

import processing.core.PApplet;

public class MainEstrellita extends PApplet {
    EstrellaRegular e1;
    Estrellita e2;
    public static void main(String[] args) {
        PApplet.main("PracticaEnClase.PracticaEnClase.Recursividad.Objetos.MainEstrellita");
    }
    public void settings(){size(1600,800);}
    public void setup(){
        e1 = new EstrellaRegular(12, new Punto2D(' ',width/4, height/2), 200, 300);
        e2 = new Estrellita(24, new Punto2D(' ',3*width/4, height/2), 150, 300);
    }
    public void draw(){
        background(255);
        e1.display(this);
        e2.display(this);
    }
}
