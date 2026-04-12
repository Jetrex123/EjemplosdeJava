package PracticaEnClase.Motion;

import processing.core.PApplet;

public class Vertical extends PApplet {
    float x, y, d=50;
    int yStep = 5;
    int Direccion = 1;

    public static void main(String[] args) {
        PApplet.main("PracticaEnClase.PracticaEnClase.Recursividad.Motion.Vertical");
    }
    public void settings(){
        size(800,800);
    }
    public void setup(){
        x = width/2;
        y = height/2;
    }
    public void draw(){
        background(255);
        circle(x, y, d);
        y = y + yStep * Direccion;
        if ((Direccion == 1 && y >= height - d / 2) || (Direccion == -1 && y <= d / 2)) {
            Direccion *= -1;
        }
    }
}
