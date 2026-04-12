package ProyectoTresEnRalla.Casillas;

import processing.core.PApplet;

public class MainCasilla extends PApplet {

    Casilla c1, c2, c3;

    public void settings() {
        size(800, 800);
    }

    public static void main(String[] args) {
        PApplet.main("ProyectoTresEnRalla.Casillas.MainCasilla");
    }

    public void setup() {
        c1 = new Casilla(0, 0, 100, 100, 200);
        c1.setValor(Casilla.VALOR.CIRCULO);

        c2 = new Casilla(1, 2, 400, 100, 200);
        c2.setValor(Casilla.VALOR.CRUZ);

        c3 = new Casilla(2, 0, 100, 400, 200);
    }

    public void draw() {
        background(200, 100, 100);
        c1.display(this);
        c2.display(this);
        c3.display(this);
    }
}
