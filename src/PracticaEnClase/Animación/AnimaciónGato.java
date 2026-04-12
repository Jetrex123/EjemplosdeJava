package PracticaEnClase.Animación;

import processing.core.PApplet;

public class AnimaciónGato extends PApplet {

    Personaje p1, p2;

    public static void main(String[] args) {
        PApplet.main("PracticaEnClase.PracticaEnClase.Recursividad.Animación.AnimaciónGato");
    }

    public void settings() {
        size(800, 800);
    }

    public void setup(){
        p1 = new Personaje(100,400,1,15,5);
        p1.loadImages(this, 4, 3, "Gato");

        p2 = new Personaje(250,450,1,15,5.2f);
        p2.loadImages(this, 2, 4, "Ratón");
        p2.setEscala(0.2f);
    }

    public void draw() {
        background(144, 238, 144);
        p1.display(this);
        p1.move(this);
        p1.updateFrame(this);

        p2.display(this);
        p2.move(this);
        //p2.updateFrame(this);
    }

}
