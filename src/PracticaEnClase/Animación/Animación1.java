package PracticaEnClase.Animación;

import processing.core.PApplet;
import processing.core.PImage;

public class Animación1 extends PApplet {

    PImage[] img;
    int numFrame = 0;
    int speed = 15;
    int x = 0;
    int dirección = 1;

    public static void main(String[] args) {
        PApplet.main("PracticaEnClase.PracticaEnClase.Recursividad.Animación.Animación1");
    }

    public void settings() {
        size(800, 800);
    }

    public void setup(){
        loadImages();
    }

    public void draw() {
        background(200, 100, 100);
        display();
        move();
        updateFrame();
    }
    public void display(){
        tint(150,250,150);
        pushMatrix();
        translate(x, height/2);
        scale(dirección, 1);
        image(img[numFrame],0,0);
        popMatrix();
    }
    public void move(){
        x+= 5*dirección;
        if(x + img[numFrame].width>=width){
            dirección = -1;
        }
        else if(x - img[numFrame].width<=0){
            dirección = 1;
        }
    }
    public void updateFrame(){
        if(frameCount%speed ==0){
            numFrame++;
            if (numFrame==8) {
                numFrame = 0;
            }
        }
    }
    public void loadImages(){
        img = new PImage[8];
        for(int i=0; i<img.length; i++){
            img[i] = loadImage("Personatge 1\\frame"+i+".png");
        }
    }
}
