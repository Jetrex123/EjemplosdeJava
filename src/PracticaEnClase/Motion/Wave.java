package PracticaEnClase.Motion;

import processing.core.PApplet;

public class Wave extends PApplet {
    float x, y, d;
    float xStep, direccion;
    float yb, amplitud, angulo, anguloStep;

    public static void main(String[] args) {
        PApplet.main("PracticaEnClase.PracticaEnClase.Recursividad.Motion.Wave");
    }
    public void settings(){
        size(800,800);
    }
    public void setup(){
        x = 0; y = height/2; d = 50;
        xStep = 1; direccion = 1;
        angulo = 0; anguloStep = 1;

    }
    public void draw(){
        background(255);
        circle( x, y, d);

        x += xStep*direccion;
        if ((x>width -d/2 && direccion==1) || (x<d/2 && direccion==-1)) {
            direccion *= -1;
            background(255);
        }
        y = yb + amplitud * sin(radians(angulo));
        angulo += anguloStep;
    }
}
