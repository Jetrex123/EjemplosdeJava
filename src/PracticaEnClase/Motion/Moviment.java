package PracticaEnClase.Motion;

import processing.core.PApplet;

public class Moviment extends PApplet {
    float x, y, d=50;

    float[] xs;
    float[] ys;
    int numTrayecto;
    float t;

    public static void main(String[] args) {
        PApplet.main("PracticaEnClase.PracticaEnClase.Recursividad.Motion.Moviment");
    }
    public void settings(){
        size(800,800);
    }
    public void setup(){
      xs = new float[9];
      ys = new float[9];
        xs[0] = 0; ys[0] = 250;
        xs[1] = 100; ys[1] = 550;
        xs[2] = 200; ys[2] = 250;
        xs[3] = 300; ys[3] = 550;
        xs[4] = 400; ys[4] = 250;
        xs[5] = 500; ys[5] = 550;
        xs[6] = 600; ys[6] = 250;
        xs[7] = 700; ys[7] = 550;
        xs[8] = 800; ys[8] = 250;


        numTrayecto = 0;
        t = 0;
    }
    public void draw() {
        background(255);

        x = xs[numTrayecto] + (xs[ (numTrayecto + 1) % xs.length] - xs[numTrayecto]) * t;
        y = ys[numTrayecto] + (ys[ (numTrayecto + 1) % ys.length] - ys[numTrayecto]) * t;
        if (t <= 1) {
            t += 0.01;
        } else {
            numTrayecto++;
            numTrayecto = numTrayecto % xs.length;
            t = 0;

        }
        for(int i = 0; i<xs.length; i++) {
            stroke (0);
            line(xs[i], ys[i], xs[ (i + 1) % xs.length], ys[ (i + 1) % ys.length]);
            fill(0);
            circle(xs[i], ys[i], 20 );
        }
        noFill();
        circle(x, y, d);
    }
}



