package PracticaEnClase.Objetos;

import static processing.core.PApplet.cos;
import static processing.core.PApplet.sin;
import static processing.core.PConstants.TWO_PI;

public class Estrellaota extends PoligonoIrregular {

    Estrellaota(int n, Punto2D centro, float radio1, float radio2){
        super(n);
        float angulo = 0;
        for(int i = 0; i<n; i++){
            float radio =  (i%8==0) ? radio1 : radio2;
            float x = centro.x + radio * cos(angulo);
            float y = centro.y + radio * sin(angulo);
            char c = Integer.toString(i).charAt(0);

            Punto2D p = new Punto2D(c , x, y);
            this.setuPuntAt(i, p);
            angulo+=TWO_PI/n;

        }
    }
}
