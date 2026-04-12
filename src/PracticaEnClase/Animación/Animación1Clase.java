package PracticaEnClase.Animación;

import processing.core.PApplet;

public class Animación1Clase extends PApplet {

    Personaje p1, p2;

    public static void main(String[] args) {
        PApplet.main("PracticaEnClase.PracticaEnClase.Recursividad.Animación.Animación1Clase");
    }

    public void settings() {
        size(800, 800);
    }

    public void setup(){
        p1 = new Personaje(100,400,1,15,5);
        p1.loadImages(this, 8, 1, "frame");

        p2 = new Personaje(300,300,-1,30,2);
        p2.loadImages(this, 10, 2, "Artboard ");
    }

    public void draw() {
        background(200, 100, 100);
        p1.display(this);
        p1.move(this);
        p1.updateFrame(this);

        p2.display(this);
        p2.move(this);
        p2.updateFrame(this);
    }

}
