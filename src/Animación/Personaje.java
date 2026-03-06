package Animación;

import processing.core.PApplet;
import processing.core.PImage;

public class Personaje {
    //Atributos
    PImage[] img;
    int numFrame = 0;
    int speedImagen;
    int speedX = 5;
    float x, y;
    int dirección;

    public Personaje(float x, float y, int dirección, int speedImagen, int speedX){
        this.x = x; this.y = y;this.dirección=dirección; this.speedImagen = speedImagen;this.speedX=speedX;
    }
    public void loadImages(PApplet p5, int numImages, int numCarpeta, String nomImages){
        img = new PImage[numImages];
        for(int i=0; i<img.length; i++){
            img[i] = p5.loadImage("Personatge " +numCarpeta+"\\"+nomImages+i+".png");
        }
    }
    public void display(PApplet p5){
        p5.tint(150,250,150);
        p5.pushMatrix();
        p5.translate(x, y);
        p5.scale(dirección, 1);
        p5.image(img[numFrame],0,0);
        p5.popMatrix();
    }
    public void move(PApplet p5){
        x+= speedX*dirección;
        if(x + img[numFrame].width>=p5.width){
            dirección = -1;
        }
        else if(x - img[numFrame].width<=0){
            dirección = 1;
        }
    }

    //fgfhjhsjkdshdfksdhk

    public void updateFrame(PApplet p5){
        if(p5.frameCount% speedImagen ==0){
            numFrame++;
            if (numFrame==img.length) {
                numFrame = 0;
            }
        }
    }
}
