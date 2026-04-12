package PracticaEnClase.Objetos;

import processing.core.PApplet;

public class MainPoligonoRegular extends PApplet {
    PoligonoR pr1;
    Pentagono pe1;

    public static void main(String[] args) {
        PApplet.main("PracticaEnClase.PracticaEnClase.Recursividad.Objetos.MainPoligonoRegular");
    }
    public void settings(){ size(800, 800);}

    public void setup(){
        pr1 = new PoligonoR(5, new Punto2D(' ', 300, 300), 200);
        pe1 = new Pentagono(new Punto2D(' ',600,400),150);
    }

    public void draw(){
        background(255);
        pr1.display(this);
        pe1.display(this);
    }
}
