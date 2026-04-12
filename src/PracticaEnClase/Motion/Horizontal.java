package PracticaEnClase.Motion;

import processing.core.PApplet;

public class Horizontal extends PApplet {
    float x, y, d = 50;
    float xStep = 1;
    int Direccion = 1;


    public static void main(String[] args) {
        PApplet.main("PracticaEnClase.PracticaEnClase.Recursividad.Motion.Horizontal");
    }

    public void settings() {
        size(800, 800);
    }

    public void setup() {
        x = width / 2;
        y = height / 2;
    }

    public void draw() {
        background(255);
        circle(x, y, d);
        x = x + xStep * Direccion;
        if ((Direccion == 1 && x >= width - d / 2) || (Direccion == -1 && x <= d / 2)) {
            Direccion *= -1;
        }
    }
}
