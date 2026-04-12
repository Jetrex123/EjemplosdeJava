package ProyectoTresEnRalla.Tableros;

import processing.core.PApplet;

public class MainTablero extends PApplet {

    Tablero t;
    final int N = 3;

    public void settings() {
        size(800, 800);
    }

    public static void main(String[] args) {
        PApplet.main("ProyectoTresEnRalla.Tableros.MainTablero");
    }

    public void setup() {
        t = new Tablero(N, width);
    }

    public void draw() {
        background(200, 100, 100);
        t.display(this);
        if(t.enJuego()){

            if(t.numTiradas%2==1) {
                t.cridadaMinimax(0, Tablero.JUGADOR.ORDENADOR);
                t.mueve(t.getMejorMovimiento(), Tablero.JUGADOR.ORDENADOR);
                t.numTiradas++;
            }
        }
        else {
            fill(200, 150);
            rect(0, 0, width, height);
            if (t.hayGanador) {
                textAlign(CENTER);
                textSize(24);
                fill(0);
                text("GANADOR " + t.ganador, width / 2, height / 2 - 20);
            }
            if (t.finalPartida) {
                textAlign(CENTER);
                textSize(24);
                fill(0);
                text("FINAL PARTIDA", width / 2, height / 2 + 20);
            }
        }
    }

    public void mousePressed(){
        if(t.enJuego() && t.numTiradas%2==0) {
            t.casillaPresionada(this);
            t.actualizaGanador();
        }
    }
    public void keyPressed(){
        if(key=='r' || key=='R'){
            t = new Tablero(N, width);
        }
    }
}
