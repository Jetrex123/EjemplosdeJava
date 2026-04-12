package PracticaEnClase.Motion;

import processing.core.PApplet;

public class Spiral extends PApplet {
    float x, y, d=10;
    float xc, yc, radi, angulo, anguloStep, radiStep;

    public static void main(String[] args) {
        PApplet.main("PracticaEnClase.PracticaEnClase.Recursividad.Motion.Spiral");
    }
    public void settings(){
        size(800,800);
    }
    public void setup(){
        xc= width/2; yc= height/2;
        radi = 0; radiStep = 0.25f;
        angulo = 0; anguloStep= 1;
    }
    public void draw(){
        //background(255);
        x = xc + radi * cos(radians(angulo));
        y = yc + radi * sin(radians(angulo));
        angulo += anguloStep;
        radi += radiStep;
        circle (x,y,d);
        if(radi>width/2){
            radi = 0;
            angulo = 0;
        }
    }
}
