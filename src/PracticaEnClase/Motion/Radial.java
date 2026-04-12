package PracticaEnClase.Motion;

import processing.core.PApplet;

public class Radial extends PApplet {
    float x, y, d=50;
    float xc, yc, radi, angulo, anguloStep;

    public static void main(String[] args) {
        PApplet.main("PracticaEnClase.PracticaEnClase.Recursividad.Motion.Radial");
    }
    public void settings(){
        size(800,800);
    }
    public void setup(){
        xc= width/2; yc= height/2;
        radi = 200;
        angulo = 0; anguloStep= 1;
    }
    public void draw(){
        background(255);
        x = xc + radi * cos(radians(angulo));
        y = yc + radi * sin(radians(angulo));
        angulo += anguloStep;
        circle (x,y,d);

    }
}
