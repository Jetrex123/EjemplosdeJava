package ProyectoTresEnRalla.Casillas;

import processing.core.PApplet;

public class Casilla {
    public enum VALOR { BLANCO, CRUZ, CIRCULO };
    public VALOR valor;
    public int fila;
    public int columna;
    int x, y, w;
    public int valorMiniMax;

    public Casilla(int f, int c, int x, int y, int w){
        this.fila = f;
        this.columna = c;
        this.valor = VALOR.BLANCO;
        this.x = x;
        this.y = y;
        this.w = w;
    }

    public void setValor(VALOR v){
        this.valor = v;
    }

    public void setValorMiniMax(int m){
        this.valorMiniMax = m;
    }

    public void display(PApplet p5){
        p5.pushStyle();
        p5.rectMode(p5.CORNER);
        p5.fill(255);
        if(estaDentro(p5.mouseX, p5.mouseY)){
            p5.fill(200);
        }
        p5.rect(x, y, w, w);
        if(valor==VALOR.CRUZ){
            p5.line(x, y, x+w, y+w);
            p5.line(x, y+w, x+w, y);
        }
        else if(valor==VALOR.CIRCULO){
            p5.ellipse(x + w/2, y + w/2, w/2, w/2);
        }
        p5.fill(0);
        p5.textAlign(p5.CENTER); p5.textSize(18);
        p5.text(this.fila+", "+this.columna, x+this.w/2, y + 20);
        p5.popStyle();
    }
    public boolean estaDentro(float x, float y){
        return (this.x<=x && x<=this.x+w && this.y<=y && y<=this.y+w);
    }
}


