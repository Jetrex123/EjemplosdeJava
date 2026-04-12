package PracticaEnClase.Objetos;

import processing.core.PApplet;

public class MainCirculo  extends PApplet {

    Circulo c1, c2, c3;
    public static void main(String[]args){
        PApplet.main("PracticaEnClase.PracticaEnClase.Recursividad.Objetos.MainCirculo");
    }

    public void  settings(){
        size(800,800);
    }

    public void setup(){
        Punto2D p1 = new Punto2D('A', width/2, height/2);
        c1 = new Circulo(p1, 300);

        c2 = new Circulo(new Punto2D('B', width/4, height/3), 100);
        if(c1.choque(c2)) {
            println("Ha choque");
            } else{
            println("No hay choque");}
    }

    public void draw(){
        background(255);
        c1.display(this);
        c2.display(this);
        if(c3!=null){
            c3.display(this);
        }
    }
    public void mousePressed() {
        Punto2D pMouse = new Punto2D('M', mouseX, mouseY);
        if (c3 == null) {
            c3 = new Circulo(pMouse, 200);
        } else {
            c3.setCentro(pMouse);
            c3.setDiametro(random(100, 300));
        }
        boolean chocalo= c3.choque(c1) || c3.choque(c2);
        println("C3 choca a C1 o C2:" + chocalo);
    }
}
